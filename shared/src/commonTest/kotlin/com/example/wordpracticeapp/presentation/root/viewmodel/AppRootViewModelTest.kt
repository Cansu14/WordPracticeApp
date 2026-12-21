package com.example.wordpracticeapp.presentation.root.viewmodel

import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.appearance.AppearanceRepository
import com.example.wordpracticeapp.domain.appearance.GetAppearanceUseCaseImpl
import com.example.wordpracticeapp.domain.appearance.SaveAppearanceUseCaseImpl
import com.example.wordpracticeapp.domain.auth.AuthRepository
import com.example.wordpracticeapp.domain.auth.AuthSessionRestoredNotifier
import com.example.wordpracticeapp.domain.auth.AuthUser
import com.example.wordpracticeapp.domain.auth.HasActiveSessionUseCaseImpl
import com.example.wordpracticeapp.domain.auth.ObserveAuthSessionRestoredUseCaseImpl
import com.example.wordpracticeapp.domain.auth.SignUpResult
import com.example.wordpracticeapp.domain.language.GetUiLanguageUseCaseImpl
import com.example.wordpracticeapp.domain.language.SaveUiLanguageUseCaseImpl
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.domain.language.UiLanguageRepository
import com.example.wordpracticeapp.presentation.root.AppRoute
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class AppRootViewModelTest {
    @BeforeTest
    fun installMainDispatcher() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @AfterTest
    fun resetMainDispatcher() {
        Dispatchers.resetMain()
    }

    @Test
    fun opensHomeWhenSessionExists() = runTest {
        val viewModel = createViewModel(hasSession = true)

        viewModel.sendIntent(AppRootIntent.Started)
        testScheduler.advanceUntilIdle()

        assertEquals(AppRoute.Home, viewModel.state.value.startDestination)
        assertTrue(viewModel.state.value.showBottomBar)
        assertFalse(viewModel.state.value.isBootstrapping)
    }

    @Test
    fun opensLoginWhenSessionMissing() = runTest {
        val viewModel = createViewModel(hasSession = false)

        viewModel.sendIntent(AppRootIntent.Started)
        testScheduler.advanceUntilIdle()

        assertEquals(AppRoute.Login, viewModel.state.value.startDestination)
        assertFalse(viewModel.state.value.showBottomBar)
    }

    @Test
    fun startedIsIdempotent() = runTest {
        var sessionChecks = 0
        val viewModel = createViewModel(
            authRepository = object : AuthRepository {
                override suspend fun signIn(email: String, password: String): AuthUser =
                    error("unused")

                override suspend fun signUp(
                    email: String,
                    password: String,
                    uiLanguageCode: String,
                ): SignUpResult = error("unused")

                override suspend fun hasActiveSession(): Boolean {
                    sessionChecks += 1
                    return false
                }

                override fun observeBecameAuthenticated() = emptyFlow<Unit>()

                override suspend fun signOut() = Unit
            },
        )

        viewModel.sendIntent(AppRootIntent.Started)
        viewModel.sendIntent(AppRootIntent.Started)
        testScheduler.advanceUntilIdle()

        assertEquals(1, sessionChecks)
        assertEquals(AppRoute.Login, viewModel.state.value.startDestination)
    }

    @Test
    fun restoresSavedAppearanceAtLaunch() = runTest {
        val viewModel = createViewModel(
            hasSession = false,
            appearanceRepository = InMemoryAppearanceRepository(AppearanceMode.Dark),
        )
        viewModel.sendIntent(AppRootIntent.Started)
        testScheduler.advanceUntilIdle()
        assertEquals(AppearanceMode.Dark, viewModel.state.value.appearance)
    }

    @Test
    fun appearanceDefaultsToSystemWhenNothingSaved() = runTest {
        val viewModel = createViewModel(hasSession = false)
        viewModel.sendIntent(AppRootIntent.Started)
        testScheduler.advanceUntilIdle()
        assertEquals(AppearanceMode.System, viewModel.state.value.appearance)
    }

    @Test
    fun selectingAppearanceAppliesAtOnceAndPersists() = runTest {
        val repository = InMemoryAppearanceRepository()
        val viewModel = createViewModel(
            hasSession = false,
            appearanceRepository = repository,
        )
        viewModel.sendIntent(AppRootIntent.AppearanceSelected(AppearanceMode.Light))
        testScheduler.advanceUntilIdle()
        assertEquals(AppearanceMode.Light, viewModel.state.value.appearance)
        assertEquals(AppearanceMode.Light, repository.saved)
    }

    @Test
    fun selectingUiLanguageAppliesAndPersists() = runTest {
        val repository = InMemoryUiLanguageRepository(UiLanguage.English)
        val viewModel = createViewModel(
            hasSession = true,
            uiLanguageRepository = repository,
        )
        viewModel.sendIntent(AppRootIntent.Started)
        testScheduler.advanceUntilIdle()
        viewModel.sendIntent(AppRootIntent.UiLanguageSelected(UiLanguage.Turkish))
        testScheduler.advanceUntilIdle()
        assertEquals(UiLanguage.Turkish, viewModel.state.value.uiLanguage)
        assertEquals(UiLanguage.Turkish, repository.saved)
    }

    private fun createViewModel(
        hasSession: Boolean = false,
        authRepository: AuthRepository = FakeAuthRepository(hasSession),
        uiLanguageRepository: UiLanguageRepository = InMemoryUiLanguageRepository(UiLanguage.English),
        appearanceRepository: AppearanceRepository = InMemoryAppearanceRepository(),
    ): AppRootViewModel {
        val testDispatcher = UnconfinedTestDispatcher()
        return AppRootViewModel(
            getAppearance = GetAppearanceUseCaseImpl(appearanceRepository, testDispatcher),
            saveAppearance = SaveAppearanceUseCaseImpl(appearanceRepository, testDispatcher),
            hasActiveSession = HasActiveSessionUseCaseImpl(authRepository, testDispatcher),
            observeAuthSessionRestored = ObserveAuthSessionRestoredUseCaseImpl(
                FakeAuthSessionRestoredNotifier(),
                authRepository,
                testDispatcher,
            ),
            getUiLanguage = GetUiLanguageUseCaseImpl(uiLanguageRepository, testDispatcher),
            saveUiLanguage = SaveUiLanguageUseCaseImpl(uiLanguageRepository, testDispatcher),
            reducer = AppRootReducer(),
        )
    }

    private class FakeAuthSessionRestoredNotifier : AuthSessionRestoredNotifier {
        private val events = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

        override fun notifySessionRestored() {
            events.tryEmit(Unit)
        }

        override fun observe(): Flow<Unit> = events.asSharedFlow()
    }

    private class InMemoryAppearanceRepository(
        var saved: AppearanceMode? = null,
    ) : AppearanceRepository {
        override suspend fun get(): AppearanceMode? = saved
        override suspend fun save(mode: AppearanceMode) {
            saved = mode
        }
    }

    private class InMemoryUiLanguageRepository(
        var saved: UiLanguage? = null,
    ) : UiLanguageRepository {
        override suspend fun get(): UiLanguage? = saved
        override suspend fun save(language: UiLanguage) {
            saved = language
        }
    }

    private class FakeAuthRepository(
        private val hasSession: Boolean,
    ) : AuthRepository {
        override suspend fun signIn(email: String, password: String): AuthUser = error("unused")

        override suspend fun signUp(
            email: String,
            password: String,
            uiLanguageCode: String,
        ): SignUpResult = error("unused")

        override suspend fun hasActiveSession(): Boolean = hasSession

        override fun observeBecameAuthenticated() = emptyFlow<Unit>()

        override suspend fun signOut() = Unit
    }
}
