package com.example.wordpracticeapp.presentation.filtercards.viewmodel

import com.example.wordpracticeapp.domain.practice.PracticeCardCount
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull

class FilterCardsReducerTest {
    private val reducer = FilterCardsReducer()

    @Test
    fun opened_setsLoading() {
        val state = FilterCardsState()
        val (next, effect) = reducer.reduce(state, FilterCardsIntent.Opened)
        assertEquals(FilterCardsStatus.Loading, next.status)
        assertNull(effect)
    }

    @Test
    fun backClicked_emitsNavigateBack() {
        val state = readyState()
        val (next, effect) = reducer.reduce(state, FilterCardsIntent.BackClicked)
        assertEquals(state, next)
        assertEquals(FilterCardsEffect.NavigateBack, effect)
    }

    @Test
    fun sessionConfigLoadSucceeded_setsReady() {
        val state = FilterCardsState()
        val config = PracticeSessionConfig.Default.copy(cardCount = PracticeCardCount.Thirty)
        val (next, effect) = reducer.reduce(
            state,
            FilterCardsIntent.SessionConfigLoadSucceeded(config),
        )
        assertNull(effect)
        val ready = next.status as FilterCardsStatus.Ready
        assertEquals(config, ready.content.sessionConfig)
    }

    @Test
    fun languageDirectionSelected_updatesSessionConfig() {
        val state = readyState()
        val (next, effect) = reducer.reduce(
            state,
            FilterCardsIntent.LanguageDirectionSelected(PracticeLanguageDirection.TranslationToWord),
        )
        assertNull(effect)
        val ready = next.status as FilterCardsStatus.Ready
        assertEquals(
            PracticeLanguageDirection.TranslationToWord,
            ready.content.sessionConfig.languageDirection,
        )
    }

    @Test
    fun applyFiltersSaveFailed_setsActionErrorOnReady() {
        val state = readyState()
        val (next, effect) = reducer.reduce(state, FilterCardsIntent.ApplyFiltersSaveFailed)
        assertNull(effect)
        val ready = next.status as FilterCardsStatus.Ready
        assertEquals(FilterCardsError.SaveConfig, ready.content.actionError)
    }

    @Test
    fun applyFiltersSaveSucceeded_emitsNavigateBack() {
        val state = readyState()
        val (next, effect) = reducer.reduce(state, FilterCardsIntent.ApplyFiltersSaveSucceeded)
        assertEquals(state, next)
        assertEquals(FilterCardsEffect.NavigateBack, effect)
    }

    private fun readyState(): FilterCardsState = FilterCardsState(
        status = FilterCardsStatus.Ready(
            content = FilterCardsReadyContent(sessionConfig = PracticeSessionConfig.Default),
        ),
    )
}