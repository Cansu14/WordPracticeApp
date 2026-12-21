package com.example.wordpracticeapp.presentation.register.viewmodel

import com.example.wordpracticeapp.domain.auth.AuthError
import com.example.wordpracticeapp.domain.auth.AuthRepository
import com.example.wordpracticeapp.domain.auth.AuthUser
import com.example.wordpracticeapp.domain.auth.SignUpResult
import com.example.wordpracticeapp.domain.auth.SignUpUseCaseImpl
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
class RegisterViewModelTest {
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

        viewModel.sendIntent(RegisterIntent.Opened)
        testScheduler.advanceUntilIdle()

        val state = viewModel.state.value
        assertEquals(RegisterStatus.Ready(), state.status)
        assertEquals(UiLanguage.Turkish, state.uiLanguage)
    }

    @Test
    fun successfulSignUpEmitsNavigateToHome() = runViewModelTest {
        val effects = mutableListOf<RegisterEffect>()
        val viewModel = createViewModel(
            signUpResult = SignUpResult.LoggedIn(AuthUser("user-1", "new@example.com")),
        )
        val collectJob = launch { viewModel.effect.collect { effects.add(it) } }

        viewModel.sendIntent(RegisterIntent.Opened)
        testScheduler.advanceUntilIdle()
        viewModel.sendIntent(RegisterIntent.EmailChanged("new@example.com"))
        viewModel.sendIntent(RegisterIntent.PasswordChanged("secret12"))
        viewModel.sendIntent(RegisterIntent.ConfirmPasswordChanged("secret12"))
        viewModel.sendIntent(RegisterIntent.CreateAccountClicked)
        testScheduler.advanceUntilIdle()

        assertEquals(RegisterEffect.NavigateToHome, effects.last())
        assertEquals(RegisterStatus.Ready(), viewModel.state.value.status)
        collectJob.cancel()
    }

    @Test
    fun emailTakenStoresAuthError() = runViewModelTest {
        val viewModel = createViewModel(signUpError = AuthError.EmailTaken())

        viewModel.sendIntent(RegisterIntent.Opened)
        testScheduler.advanceUntilIdle()
        viewModel.sendIntent(RegisterIntent.EmailChanged("taken@example.com"))
        viewModel.sendIntent(RegisterIntent.PasswordChanged("secret12"))
        viewModel.sendIntent(RegisterIntent.ConfirmPasswordChanged("secret12"))
        viewModel.sendIntent(RegisterIntent.CreateAccountClicked)
        testScheduler.advanceUntilIdle()

        val ready = viewModel.state.value.status as RegisterStatus.Ready
        assertEquals(RegisterSubmitPhase.Failed, ready.submitPhase)
        assertTrue(ready.formError is AuthError.EmailTaken)
    }

    @Test
    fun emailConfirmationRequiredStaysOnRegister() = runViewModelTest {
        val effects = mutableListOf<RegisterEffect>()
        val viewModel = createViewModel(signUpResult = SignUpResult.EmailConfirmationRequired)
        val collectJob = launch { viewModel.effect.collect { effects.add(it) } }

        viewModel.sendIntent(RegisterIntent.Opened)
        testScheduler.advanceUntilIdle()
        viewModel.sendIntent(RegisterIntent.EmailChanged("new@example.com"))
        viewModel.sendIntent(RegisterIntent.PasswordChanged("secret12"))
        viewModel.sendIntent(RegisterIntent.ConfirmPasswordChanged("secret12"))
        viewModel.sendIntent(RegisterIntent.CreateAccountClicked)
        testScheduler.advanceUntilIdle()

        assertTrue(effects.none { it == RegisterEffect.NavigateToHome })
        val ready = viewModel.state.value.status as RegisterStatus.Ready
        assertEquals(RegisterSubmitPhase.Idle, ready.submitPhase)
        assertTrue(ready.showEmailConfirmation)
        collectJob.cancel()
    }

    private fun createViewModel(
        savedLanguage: UiLanguage? = UiLanguage.English,
        signUpResult: SignUpResult = SignUpResult.LoggedIn(AuthUser("user-1", "user@example.com")),
        signUpError: AuthError? = null,
    ): RegisterViewModel {
        val uiLanguageRepository = object : UiLanguageRepository {
            override suspend fun get(): UiLanguage? = savedLanguage
            override suspend fun save(language: UiLanguage) = Unit
        }
        val getUiLanguage = GetUiLanguageUseCaseImpl(uiLanguageRepository, Dispatchers.Main)
        return RegisterViewModel(
            getUiLanguage = getUiLanguage,
            signUp = SignUpUseCaseImpl(
                authRepository = FakeAuthRepository(signUpResult, signUpError),
                getUiLanguage = getUiLanguage,
                coroutineContext = Dispatchers.Main,
            ),
            reducer = RegisterReducer(),
        )
    }

    private class FakeAuthRepository(
        private val signUpResult: SignUpResult,
        private val signUpError: AuthError?,
    ) : AuthRepository {
        override suspend fun signIn(email: String, password: String): AuthUser = error("unused")

        override suspend fun signUp(
            email: String,
            password: String,
            uiLanguageCode: String,
        ): SignUpResult {
            signUpError?.let { throw it }
            return signUpResult
        }

        override suspend fun hasActiveSession(): Boolean = false

        override fun observeBecameAuthenticated() = emptyFlow<Unit>()

        override suspend fun signOut() = Unit
    }
}
