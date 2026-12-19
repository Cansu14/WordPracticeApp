package com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel

import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeDeck
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.domain.practice.PracticeMultipleChoiceItem
import com.example.wordpracticeapp.domain.practice.PracticePromptItem
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeAnswerOutcome
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PracticeMultipleChoiceReducerTest {
    private val reducer = PracticeMultipleChoiceReducer()

    @Test
    fun applyClicked_gradesSelectedWrongCorrectAndUnselectedAsNotAnswered() {
        val ready = loadedReady()
        val selectedFirst = reducer.reduce(
            ready,
            PracticeMultipleChoiceIntent.OptionSelected("1", "titiz"),
        ).first
        val selectedSecond = reducer.reduce(
            selectedFirst,
            PracticeMultipleChoiceIntent.OptionSelected("2", "geçici"),
        ).first
        val (applied, effect) = reducer.reduce(selectedSecond, PracticeMultipleChoiceIntent.ApplyClicked)
        assertNull(effect)
        val content = (applied.status as PracticeMultipleChoiceStatus.Ready).content
        assertTrue(content.pageApplied)
        assertEquals(PracticeAnswerOutcome.Wrong, content.questions[0].outcome)
        assertEquals(PracticeAnswerOutcome.Correct, content.questions[1].outcome)
        assertEquals(PracticeAnswerOutcome.NotAnswered, content.questions[2].outcome)
        assertNull(content.questions[5].outcome)
    }

    @Test
    fun nextPageClicked_afterApply_advancesAndUnlocksPage() {
        val applied = applyFirstPage()
        val (next, effect) = reducer.reduce(applied, PracticeMultipleChoiceIntent.NextPageClicked)
        assertNull(effect)
        val content = (next.status as PracticeMultipleChoiceStatus.Ready).content
        assertEquals(1, content.pageIndex)
        assertFalse(content.pageApplied)
        assertEquals("6", content.pageQuestions().single().wordId)
    }

    @Test
    fun applyClicked_unselectedQuestion_isNotAnswered() {
        val ready = loadedReady()
        val (applied, _) = reducer.reduce(ready, PracticeMultipleChoiceIntent.ApplyClicked)
        val content = (applied.status as PracticeMultipleChoiceStatus.Ready).content
        assertEquals(PracticeAnswerOutcome.NotAnswered, content.questions[0].outcome)
        assertEquals(PracticeAnswerOutcome.NotAnswered, content.questions[1].outcome)
    }

    @Test
    fun optionSelected_afterApply_isIgnored() {
        val applied = applyFirstPage()
        val (next, _) = reducer.reduce(
            applied,
            PracticeMultipleChoiceIntent.OptionSelected("1", "belagatli"),
        )
        val content = (next.status as PracticeMultipleChoiceStatus.Ready).content
        assertEquals("titiz", content.questions[0].selectedOption)
    }

    @Test
    fun backClicked_onFirstPage_navigatesBack() {
        val ready = loadedReady()
        val (_, effect) = reducer.reduce(ready, PracticeMultipleChoiceIntent.BackClicked)
        assertEquals(PracticeMultipleChoiceEffect.NavigateBack, effect)
    }

    @Test
    fun backClicked_onLaterPage_returnsToPreviousAppliedPage() {
        val applied = applyFirstPage()
        val advanced = reducer.reduce(applied, PracticeMultipleChoiceIntent.NextPageClicked).first
        val (back, effect) = reducer.reduce(advanced, PracticeMultipleChoiceIntent.BackClicked)
        assertNull(effect)
        val content = (back.status as PracticeMultipleChoiceStatus.Ready).content
        assertEquals(0, content.pageIndex)
        assertTrue(content.pageApplied)
    }

    private fun loadedReady(): PracticeMultipleChoiceState {
        val (state, _) = reducer.reduce(
            PracticeMultipleChoiceState(),
            PracticeMultipleChoiceIntent.DeckLoadSucceeded(sampleDeck()),
        )
        return state
    }

    private fun applyFirstPage(): PracticeMultipleChoiceState {
        val ready = loadedReady()
        val selected = reducer.reduce(
            ready,
            PracticeMultipleChoiceIntent.OptionSelected("1", "titiz"),
        ).first
        return reducer.reduce(selected, PracticeMultipleChoiceIntent.ApplyClicked).first
    }

    private fun sampleDeck(): PracticeDeck {
        val prompts = listOf(
            prompt("1", "Eloquent", "belagatli"),
            prompt("2", "Ephemeral", "geçici"),
            prompt("3", "Resilient", "dirençli"),
            prompt("4", "Candid", "açık sözlü"),
            prompt("5", "Novel", "yeni"),
            prompt("6", "Lucid", "berrak"),
        )
        return PracticeDeck(
            challengeMode = PracticeChallengeMode.MultipleChoice,
            languageDirection = PracticeLanguageDirection.WordToTranslation,
            prompts = prompts,
            multipleChoiceItems = prompts.map { prompt ->
                PracticeMultipleChoiceItem(
                    prompt = prompt,
                    options = listOf(prompt.answerText, "titiz", "ufuk", "fısıltı").distinct(),
                )
            },
        )
    }

    private fun prompt(id: String, term: String, translation: String) = PracticePromptItem(
        wordId = id,
        promptText = term,
        answerText = translation,
        categoryName = "Time",
    )
}
