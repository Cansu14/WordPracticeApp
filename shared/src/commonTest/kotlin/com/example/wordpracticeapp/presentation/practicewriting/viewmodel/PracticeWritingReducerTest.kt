package com.example.wordpracticeapp.presentation.practicewriting.viewmodel

import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeDeck
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.domain.practice.PracticePromptItem
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeAnswerOutcome
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PracticeWritingReducerTest {
    private val reducer = PracticeWritingReducer()

    @Test
    fun hintClicked_revealsNextLetterIntoTheField() {
        val ready = loadedReady()
        val (next, _) = reducer.reduce(ready, PracticeWritingIntent.HintClicked)
        val content = (next.status as PracticeWritingStatus.Ready).content
        assertEquals("d", content.typedAnswer)
        assertEquals(1, content.hintedLength)
        assertFalse(content.usedFullHint)
    }

    @Test
    fun hintClicked_untilFullAnswer_gradesNotAnsweredAndSkipsCheck() {
        var state = loadedReady()
        repeat("dirençli".length) {
            state = reducer.reduce(state, PracticeWritingIntent.HintClicked).first
        }
        val content = (state.status as PracticeWritingStatus.Ready).content
        assertEquals("dirençli", content.typedAnswer)
        assertTrue(content.usedFullHint)
        assertTrue(content.graded)
        assertEquals(PracticeAnswerOutcome.NotAnswered, content.outcomes.single())
        val afterCheck = reducer.reduce(state, PracticeWritingIntent.CheckClicked).first
        val checked = (afterCheck.status as PracticeWritingStatus.Ready).content
        assertEquals(1, checked.outcomes.size)
        val afterNext = reducer.reduce(afterCheck, PracticeWritingIntent.NextClicked).first
        val advanced = (afterNext.status as PracticeWritingStatus.Ready).content
        assertEquals(PracticeAnswerOutcome.NotAnswered, advanced.outcomes.single())
        assertEquals(1, advanced.currentIndex)
        assertFalse(advanced.graded)
        assertFalse(advanced.usedFullHint)
    }

    @Test
    fun checkClicked_correctAnswer_gradesCorrect() {
        val ready = loadedReady()
        val typed = reducer.reduce(ready, PracticeWritingIntent.AnswerChanged("Dirençli")).first
        val (checked, _) = reducer.reduce(typed, PracticeWritingIntent.CheckClicked)
        val content = (checked.status as PracticeWritingStatus.Ready).content
        assertTrue(content.graded)
        assertEquals(PracticeAnswerOutcome.Correct, content.outcomes.single())
    }

    @Test
    fun checkClicked_wrongAnswer_gradesWrong() {
        val ready = loadedReady()
        val typed = reducer.reduce(ready, PracticeWritingIntent.AnswerChanged("yanlis")).first
        val (checked, _) = reducer.reduce(typed, PracticeWritingIntent.CheckClicked)
        val content = (checked.status as PracticeWritingStatus.Ready).content
        assertEquals(PracticeAnswerOutcome.Wrong, content.outcomes.single())
    }

    @Test
    fun checkClicked_emptyAnswer_gradesNotAnswered() {
        val ready = loadedReady()
        val (checked, _) = reducer.reduce(ready, PracticeWritingIntent.CheckClicked)
        val content = (checked.status as PracticeWritingStatus.Ready).content
        assertEquals(PracticeAnswerOutcome.NotAnswered, content.outcomes.single())
    }

    @Test
    fun backClicked_onFirstQuestion_navigatesBack() {
        val ready = loadedReady()
        val (_, effect) = reducer.reduce(ready, PracticeWritingIntent.BackClicked)
        assertEquals(PracticeWritingEffect.NavigateBack, effect)
    }

    @Test
    fun backClicked_onLaterQuestion_restoresPreviousAnswer() {
        val ready = loadedReady()
        val typed = reducer.reduce(ready, PracticeWritingIntent.AnswerChanged("Dirençli")).first
        val checked = reducer.reduce(typed, PracticeWritingIntent.CheckClicked).first
        val advanced = reducer.reduce(checked, PracticeWritingIntent.NextClicked).first
        assertEquals(1, (advanced.status as PracticeWritingStatus.Ready).content.currentIndex)
        val (back, effect) = reducer.reduce(advanced, PracticeWritingIntent.BackClicked)
        assertNull(effect)
        val content = (back.status as PracticeWritingStatus.Ready).content
        assertEquals(0, content.currentIndex)
        assertTrue(content.graded)
        assertEquals("Dirençli", content.typedAnswer)
        assertEquals(PracticeAnswerOutcome.Correct, content.latestOutcome())
    }

    private fun loadedReady(): PracticeWritingState {
        val (state, _) = reducer.reduce(
            PracticeWritingState(),
            PracticeWritingIntent.DeckLoadSucceeded(sampleDeck()),
        )
        return state
    }

    private fun sampleDeck() = PracticeDeck(
        challengeMode = PracticeChallengeMode.Writing,
        languageDirection = PracticeLanguageDirection.WordToTranslation,
        prompts = listOf(
            PracticePromptItem(
                wordId = "1",
                promptText = "Resilient",
                answerText = "dirençli",
                categoryName = "Personality",
            ),
            PracticePromptItem(
                wordId = "2",
                promptText = "Eloquent",
                answerText = "belagatli",
                categoryName = "Communication",
            ),
        ),
    )
}
