package com.example.wordpracticeapp.presentation.practiceresult.viewmodel

import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeSessionResult
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PracticeResultReducerTest {
    private val reducer = PracticeResultReducer()

    @Test
    fun opened_setsLoading() {
        val (next, effect) = reducer.reduce(
            PracticeResultState(status = PracticeResultStatus.Error(PracticeGameplayError.LoadFailed)),
            PracticeResultIntent.Opened,
        )
        assertTrue(next.status is PracticeResultStatus.Loading)
        assertNull(effect)
    }

    @Test
    fun resultLoadSucceeded_setsReady() {
        val result = PracticeSessionResult.Scored(
            challengeMode = PracticeChallengeMode.MultipleChoice,
            correctCount = 3,
            wrongCount = 1,
            notAnsweredCount = 0,
            totalCount = 4,
        )
        val (next, effect) = reducer.reduce(
            PracticeResultState(),
            PracticeResultIntent.ResultLoadSucceeded(result),
        )
        assertNull(effect)
        assertEquals(result, (next.status as PracticeResultStatus.Ready).result)
    }

    @Test
    fun resultLoadFailed_setsError() {
        val (next, effect) = reducer.reduce(
            PracticeResultState(),
            PracticeResultIntent.ResultLoadFailed(PracticeGameplayError.EmptyDeck),
        )
        assertNull(effect)
        assertEquals(
            PracticeGameplayError.EmptyDeck,
            (next.status as PracticeResultStatus.Error).error,
        )
    }

    @Test
    fun restartClicked_navigatesRestart() {
        val (_, effect) = reducer.reduce(
            PracticeResultState(),
            PracticeResultIntent.RestartClicked,
        )
        assertEquals(PracticeResultEffect.NavigateRestart, effect)
    }

    @Test
    fun doneClicked_navigatesToPracticeTab() {
        val (_, effect) = reducer.reduce(
            PracticeResultState(),
            PracticeResultIntent.DoneClicked,
        )
        assertEquals(PracticeResultEffect.NavigateToPracticeTab, effect)
    }
}
