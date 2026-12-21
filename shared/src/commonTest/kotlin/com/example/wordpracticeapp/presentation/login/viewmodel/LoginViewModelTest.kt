package com.example.wordpracticeapp.presentation.login.viewmodel

import com.example.wordpracticeapp.domain.auth.AuthError
import com.example.wordpracticeapp.domain.auth.AuthRepository
import com.example.wordpracticeapp.domain.auth.AuthUser
import com.example.wordpracticeapp.domain.auth.SignInUseCaseImpl
import com.example.wordpracticeapp.domain.auth.SignUpResult
import com.example.wordpracticeapp.domain.language.GetUiLanguageUseCaseImpl
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.domain.language.UiLanguageRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {
    private fun runViewModelTest(block: suspend TestScope.() -> Unit) = runTest {
        Dispatchers.setMain(UnconfinedTestDispatcher(testScheduler))
        try {
            block()
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun openedLoadsSavedUiLanguage() = runViewModelTest {
        val viewModel = createViewModel(savedLanguage = UiLanguage.Turkish)

        viewModel.sendIntent(LoginIntent.Opened)
        testScheduler.advanceUntilIdle()

        val state = viewModel.state.value
        assertEquals(LoginStatus.Ready(), state.status)
        assertEquals(UiLanguage.Turkish, state.uiLanguage)
    }

    @Test
    fun successfulSignInEmitsNavigateToHome() = runViewModelTest {
        val effects = mutableListOf<LoginEffect>()
        val viewModel = createViewModel(
            signInUser = AuthUser("user-1", "tester@example.com"),
        )
        val collectJob = launch { viewModel.effect.collect { effects.add(it) } }

        viewModel.sendIntent(LoginIntent.Opened)
        testScheduler.advanceUntilIdle()
        viewModel.sendIntent(LoginIntent.EmailChanged("tester@example.com"))
        viewModel.sendIntent(LoginIntent.PasswordChanged("secret12"))
        viewModel.sendIntent(LoginIntent.LogInClicked)
        testScheduler.advanceUntilIdle()

        assertEquals(LoginEffect.NavigateToHome, effects.last())
        assertEquals(LoginStatus.Ready(), viewModel.state.value.status)
        collectJob.cancel()
    }

    @Test
    fun invalidCredentialsStoresAuthError() = runViewModelTest {
        val viewModel = createViewModel(signInError = AuthError.InvalidCredentials())

        viewModel.sendIntent(LoginIntent.Opened)
        testScheduler.advanceUntilIdle()
        viewModel.sendIntent(LoginIntent.EmailChanged("tester@example.com"))
        viewModel.sendIntent(LoginIntent.PasswordChanged("wrong-password"))
        viewModel.sendIntent(LoginIntent.LogInClicked)
        testScheduler.advanceUntilIdle()

        val ready = viewModel.state.value.status as LoginStatus.Ready
        assertEquals(LoginSubmitPhase.Failed, ready.submitPhase)
        assertTrue(ready.formError is AuthError.InvalidCredentials)
    }

    @Test
    fun emptyEmailDoesNotCallSignIn() = runViewModelTest {
        val authRepository = RecordingAuthRepository()
        val viewModel = createViewModel(authRepository = authRepository)

        viewModel.sendIntent(LoginIntent.Opened)
        testScheduler.advanceUntilIdle()
        viewModel.sendIntent(LoginIntent.EmailChanged(""))
        viewModel.sendIntent(LoginIntent.PasswordChanged("secret12"))
        viewModel.sendIntent(LoginIntent.LogInClicked)
        testScheduler.advanceUntilIdle()

        assertEquals(0, authRepository.signInCalls)
        val ready = viewModel.state.value.status as LoginStatus.Ready
        assertEquals(LoginSubmitPhase.Idle, ready.submitPhase)
        assertEquals(LoginEmailValidationError.Blank, ready.fieldErrors.email)
    }

    private fun createViewModel(
        savedLanguage: UiLanguage? = UiLanguage.English,
        signInUser: AuthUser = AuthUser("user-1", "user@example.com"),
        signInError: AuthError? = null,
        authRepository: AuthRepository = FakeAuthRepository(signInUser, signInError),
    ): LoginViewModel {
        val uiLanguageRepository = object : UiLanguageRepository {
            override suspend fun get(): UiLanguage? = savedLanguage
            override suspend fun save(language: UiLanguage) = Unit
        }
        return LoginViewModel(
            getUiLanguage = GetUiLanguageUseCaseImpl(uiLanguageRepository, Dispatchers.Main),
            signIn = SignInUseCaseImpl(
                authRepository = authRepository,
                coroutineContext = Dispatchers.Main,
            ),
            reducer = LoginReducer(),
        )
    }

    private class FakeAuthRepository(
        private val signInUser: AuthUser,
        private val signInError: AuthError?,
    ) : AuthRepository {
        override suspend fun signIn(email: String, password: String): AuthUser {
            signInError?.let { throw it }
            return signInUser
        }

        override suspend fun signUp(
            email: String,
            password: String,
            uiLanguageCode: String,
        ): SignUpResult = error("unused")

        override suspend fun hasActiveSession(): Boolean = false

        override fun observeBecameAuthenticated() = emptyFlow<Unit>()

        override suspend fun signOut() = Unit
    }

    private class RecordingAuthRepository : AuthRepository {
        var signInCalls = 0

        override suspend fun signIn(email: String, password: String): AuthUser {
            signInCalls += 1
            return AuthUser("user-1", email)
        }

        override suspend fun signUp(
            email: String,
            password: String,
            uiLanguageCode: String,
        ): SignUpResult = error("unused")

        override suspend fun hasActiveSession(): Boolean = false

        override fun observeBecameAuthenticated() = emptyFlow<Unit>()

        override suspend fun signOut() = Unit
    }
}
