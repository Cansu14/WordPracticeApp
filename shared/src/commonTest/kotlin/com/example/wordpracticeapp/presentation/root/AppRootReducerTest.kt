package com.example.wordpracticeapp.presentation.root

import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootEffect
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootIntent
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootReducer
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootState
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class AppRootReducerTest {
    private val reducer = AppRootReducer()

    @Test
    fun started_setsBootstrapping() {
        val (next, effect) = reducer.reduce(AppRootState(), AppRootIntent.Started)
        assertEquals(true, next.isBootstrapping)
        assertNull(effect)
    }

    @Test
    fun bootstrapResolved_withoutSession_opensLogin_hidesBottomBar() {
        val (next, effect) = reducer.reduce(
            AppRootState(isBootstrapping = true),
            AppRootIntent.BootstrapResolved(
                appearance = AppearanceMode.Dark,
                hasActiveSession = false,
                uiLanguage = UiLanguage.Turkish,
            ),
        )
        assertFalse(next.isBootstrapping)
        assertEquals(AppRoute.Login, next.startDestination)
        assertEquals(AppRoute.Login, next.currentRoute)
        assertFalse(next.showBottomBar)
        assertEquals(AppearanceMode.Dark, next.appearance)
        assertEquals(UiLanguage.Turkish, next.uiLanguage)
        assertNull(effect)
    }

    @Test
    fun bootstrapResolved_withSession_opensHome_showsBottomBar() {
        val (next, effect) = reducer.reduce(
            AppRootState(isBootstrapping = true),
            AppRootIntent.BootstrapResolved(
                appearance = AppearanceMode.Light,
                hasActiveSession = true,
                uiLanguage = UiLanguage.English,
            ),
        )
        assertFalse(next.isBootstrapping)
        assertEquals(AppRoute.Home, next.startDestination)
        assertEquals(AppRoute.Home, next.currentRoute)
        assertTrue(next.showBottomBar)
        assertNull(effect)
    }

    @Test
    fun routeChanged_toNestedFlow_hidesBottomBar() {
        val (next, effect) = reducer.reduce(
            AppRootState(
                isBootstrapping = false,
                startDestination = AppRoute.Home,
                currentRoute = AppRoute.Home,
                showBottomBar = true,
            ),
            AppRootIntent.RouteChanged(AppRoute.FilterCards),
        )
        assertEquals(AppRoute.FilterCards, next.currentRoute)
        assertFalse(next.showBottomBar)
        assertNull(effect)
    }

    @Test
    fun routeChanged_toMainTab_showsBottomBar() {
        val (next, effect) = reducer.reduce(
            AppRootState(
                isBootstrapping = false,
                startDestination = AppRoute.Home,
                currentRoute = AppRoute.FilterCards,
                showBottomBar = false,
            ),
            AppRootIntent.RouteChanged(AppRoute.Practice),
        )
        assertEquals(AppRoute.Practice, next.currentRoute)
        assertTrue(next.showBottomBar)
        assertNull(effect)
    }

    @Test
    fun authSessionRestored_beforeReady_marksPendingHome() {
        val (next, effect) = reducer.reduce(
            AppRootState(isBootstrapping = true),
            AppRootIntent.AuthSessionRestored,
        )
        assertTrue(next.pendingHomeAfterAuth)
        assertNull(effect)
    }

    @Test
    fun authSessionRestored_whenReady_navigatesHome() {
        val (next, effect) = reducer.reduce(
            AppRootState(
                isBootstrapping = false,
                startDestination = AppRoute.Login,
                currentRoute = AppRoute.Login,
                showBottomBar = false,
            ),
            AppRootIntent.AuthSessionRestored,
        )
        assertEquals(AppRoute.Home, next.currentRoute)
        assertTrue(next.showBottomBar)
        assertEquals(AppRootEffect.NavigateToHome, effect)
    }

    @Test
    fun bootstrapResolved_respectsPendingHomeAfterAuth() {
        val (next, effect) = reducer.reduce(
            AppRootState(isBootstrapping = true, pendingHomeAfterAuth = true),
            AppRootIntent.BootstrapResolved(
                appearance = AppearanceMode.Light,
                hasActiveSession = false,
                uiLanguage = UiLanguage.English,
            ),
        )
        assertEquals(AppRoute.Home, next.startDestination)
        assertFalse(next.pendingHomeAfterAuth)
        assertNull(effect)
    }
}
