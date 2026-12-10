package com.example.wordpracticeapp.presentation.root

import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootIntent
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootReducer
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootState
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull

class AppRootReducerTest {
    private val reducer = AppRootReducer()

    @Test
    fun started_setsBootstrapping() {
        val (next, effect) = reducer.reduce(AppRootState(), AppRootIntent.Started)
        assertEquals(true, next.isBootstrapping)
        assertNull(effect)
    }

    @Test
    fun bootstrapResolved_withoutSession_opensLogin() {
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
        assertEquals(AppearanceMode.Dark, next.appearance)
        assertEquals(UiLanguage.Turkish, next.uiLanguage)
        assertNull(effect)
    }

    @Test
    fun bootstrapResolved_withSession_opensHome() {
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
        assertNull(effect)
    }
}