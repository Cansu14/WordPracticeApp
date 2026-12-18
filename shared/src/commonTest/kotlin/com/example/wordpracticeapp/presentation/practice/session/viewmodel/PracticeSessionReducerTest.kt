package com.example.wordpracticeapp.presentation.practice.session.viewmodel

import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PracticeSessionReducerTest {
    private val reducer = PracticeSessionReducer()

    @Test
    fun opened_setsLoading() {
        val (next, effect) = reducer.reduce(
            PracticeSessionState(status = PracticeSessionStatus.EmptyDeck),
            PracticeSessionIntent.Opened,
        )
        assertTrue(next.status is PracticeSessionStatus.Loading)
        assertNull(effect)
    }

    @Test
    fun loadingModeResolved_setsChallengeModeOnLoading() {
        val (next, effect) = reducer.reduce(
            PracticeSessionState(),
            PracticeSessionIntent.LoadingModeResolved(PracticeChallengeMode.MultipleChoice),
        )
        val loading = next.status as PracticeSessionStatus.Loading
        assertEquals(PracticeChallengeMode.MultipleChoice, loading.challengeMode)
        assertNull(effect)
    }

    @Test
    fun deckReady_keepsLoadingAndNavigatesToGameplay() {
        val (next, effect) = reducer.reduce(
            PracticeSessionState(),
            PracticeSessionIntent.DeckReady(PracticeChallengeMode.Writing),
        )
        val loading = next.status as PracticeSessionStatus.Loading
        assertEquals(PracticeChallengeMode.Writing, loading.challengeMode)
        assertEquals(
            PracticeSessionEffect.NavigateToGameplay(PracticeChallengeMode.Writing),
            effect,
        )
    }

    @Test
    fun deckEmpty_setsEmptyStatus() {
        val (next, effect) = reducer.reduce(
            PracticeSessionState(),
            PracticeSessionIntent.DeckEmpty,
        )
        assertTrue(next.status is PracticeSessionStatus.EmptyDeck)
        assertNull(effect)
    }

    @Test
    fun launchLoadFailed_setsFailedStatus() {
        val (next, effect) = reducer.reduce(
            PracticeSessionState(),
            PracticeSessionIntent.LaunchLoadFailed,
        )
        assertTrue(next.status is PracticeSessionStatus.LaunchLoadFailed)
        assertNull(effect)
    }

    @Test
    fun backClicked_emitsNavigateBack() {
        val (next, effect) = reducer.reduce(
            PracticeSessionState(),
            PracticeSessionIntent.BackClicked,
        )
        assertEquals(PracticeSessionEffect.NavigateBack, effect)
        assertTrue(next.status is PracticeSessionStatus.Loading)
    }
}
