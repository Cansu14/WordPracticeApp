package com.example.wordpracticeapp.presentation.home.viewmodel

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class HomeReducerTest {
    private val reducer = HomeReducer()

    @Test
    fun opened_becomesReady() {
        val (next, effect) = reducer.reduce(HomeState(), HomeIntent.Opened)
        assertEquals(HomeStatus.Ready, next.status)
        assertEquals(null, effect)
    }

    @Test
    fun startPractice_emitsNavigateEffect() {
        val (next, effect) = reducer.reduce(
            HomeState(status = HomeStatus.Ready),
            HomeIntent.StartPracticeClicked,
        )
        assertEquals(HomeStatus.Ready, next.status)
        assertIs<HomeEffect.NavigateToPractice>(effect)
    }
}