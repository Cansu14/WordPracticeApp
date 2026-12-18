package com.example.wordpracticeapp.presentation.root

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AppRouteTest {
    @Test
    fun showsBottomBar_onMainTabs() {
        assertTrue(AppRoute.showsBottomBar(AppRoute.Home))
        assertTrue(AppRoute.showsBottomBar(AppRoute.Words))
        assertTrue(AppRoute.showsBottomBar(AppRoute.Practice))
        assertTrue(AppRoute.showsBottomBar(AppRoute.Profile))
    }

    @Test
    fun showsBottomBar_hiddenOnAuthAndNestedFlows() {
        assertFalse(AppRoute.showsBottomBar(null))
        assertFalse(AppRoute.showsBottomBar(AppRoute.Login))
        assertFalse(AppRoute.showsBottomBar(AppRoute.Register))
        assertFalse(AppRoute.showsBottomBar(AppRoute.AddWord))
        assertFalse(AppRoute.showsBottomBar(AppRoute.EditCategories))
        assertFalse(AppRoute.showsBottomBar(AppRoute.FilterCards))
        assertFalse(AppRoute.showsBottomBar(AppRoute.PracticeSession))
        assertFalse(AppRoute.showsBottomBar(AppRoute.PracticeMultipleChoice))
        assertFalse(AppRoute.showsBottomBar(AppRoute.PracticeWriting))
        assertFalse(AppRoute.showsBottomBar(AppRoute.PracticeCardOnly))
        assertFalse(AppRoute.showsBottomBar(AppRoute.PracticeResult))
    }
}
