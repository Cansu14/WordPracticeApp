package com.example.wordpracticeapp.presentation.practicecardonly.viewmodel

import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeDeck
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.domain.practice.PracticePromptItem
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PracticeCardOnlyReducerTest {
    private val reducer = PracticeCardOnlyReducer()

    @Test
    fun deckLoadSucceeded_buildsCardsOnFirstPage() {
        val (state, effect) = reducer.reduce(
            PracticeCardOnlyState(),
            PracticeCardOnlyIntent.DeckLoadSucceeded(sampleDeck(cardCount = 6)),
        )
        assertNull(effect)
        val content = (state.status as PracticeCardOnlyStatus.Ready).content
        assertEquals(6, content.cards.size)
        assertEquals(0, content.pageIndex)
        assertEquals(5, content.pageCards().size)
        assertFalse(content.cards.any { it.revealed })
    }

    @Test
    fun deckLoadSucceeded_wrongMode_isError() {
        val deck = sampleDeck(cardCount = 2).copy(challengeMode = PracticeChallengeMode.Writing)
        val (state, _) = reducer.reduce(
            PracticeCardOnlyState(),
            PracticeCardOnlyIntent.DeckLoadSucceeded(deck),
        )
        assertEquals(
            PracticeGameplayError.LoadFailed,
            (state.status as PracticeCardOnlyStatus.Error).error,
        )
    }

    @Test
    fun cardRevealClicked_revealsMatchingCardOnly() {
        val ready = loadedReady(cardCount = 3)
        val (next, effect) = reducer.reduce(
            ready,
            PracticeCardOnlyIntent.CardRevealClicked("2"),
        )
        assertNull(effect)
        val cards = (next.status as PracticeCardOnlyStatus.Ready).content.cards
        assertFalse(cards[0].revealed)
        assertTrue(cards[1].revealed)
        assertFalse(cards[2].revealed)
    }

    @Test
    fun nextPageClicked_advancesWhenMoreCardsRemain() {
        val ready = loadedReady(cardCount = 6)
        val (next, effect) = reducer.reduce(ready, PracticeCardOnlyIntent.NextPageClicked)
        assertNull(effect)
        val content = (next.status as PracticeCardOnlyStatus.Ready).content
        assertEquals(1, content.pageIndex)
        assertEquals(listOf("6"), content.pageCards().map { it.wordId })
    }

    @Test
    fun nextPageClicked_onLastPage_isIgnored() {
        val ready = loadedReady(cardCount = 2)
        val (next, _) = reducer.reduce(ready, PracticeCardOnlyIntent.NextPageClicked)
        assertEquals(0, (next.status as PracticeCardOnlyStatus.Ready).content.pageIndex)
    }

    @Test
    fun resultSaveSucceeded_navigatesToResult() {
        val ready = loadedReady(cardCount = 2)
        val (_, effect) = reducer.reduce(ready, PracticeCardOnlyIntent.ResultSaveSucceeded)
        assertEquals(PracticeCardOnlyEffect.NavigateToResult, effect)
    }

    @Test
    fun backClicked_onFirstPage_navigatesBack() {
        val ready = loadedReady(cardCount = 6)
        val (_, effect) = reducer.reduce(ready, PracticeCardOnlyIntent.BackClicked)
        assertEquals(PracticeCardOnlyEffect.NavigateBack, effect)
    }

    @Test
    fun backClicked_onLaterPage_returnsToPreviousPage() {
        val ready = loadedReady(cardCount = 6)
        val advanced = reducer.reduce(ready, PracticeCardOnlyIntent.NextPageClicked).first
        val (back, effect) = reducer.reduce(advanced, PracticeCardOnlyIntent.BackClicked)
        assertNull(effect)
        assertEquals(0, (back.status as PracticeCardOnlyStatus.Ready).content.pageIndex)
    }

    private fun loadedReady(cardCount: Int): PracticeCardOnlyState {
        val (state, _) = reducer.reduce(
            PracticeCardOnlyState(),
            PracticeCardOnlyIntent.DeckLoadSucceeded(sampleDeck(cardCount)),
        )
        return state
    }

    private fun sampleDeck(cardCount: Int): PracticeDeck {
        val prompts = (1..cardCount).map { index ->
            PracticePromptItem(
                wordId = index.toString(),
                promptText = "Term $index",
                answerText = "Answer $index",
                categoryName = "General",
            )
        }
        return PracticeDeck(
            challengeMode = PracticeChallengeMode.CardOnly,
            languageDirection = PracticeLanguageDirection.WordToTranslation,
            prompts = prompts,
            multipleChoiceItems = emptyList(),
        )
    }
}
