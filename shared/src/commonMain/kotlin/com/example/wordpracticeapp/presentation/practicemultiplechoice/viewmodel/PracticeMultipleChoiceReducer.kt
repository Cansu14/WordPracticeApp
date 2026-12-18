package com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeDeck
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeAnswerOutcome
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import com.example.wordpracticeapp.presentation.practice.gameplay.answersMatch
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

class PracticeMultipleChoiceReducer :
    Reducer<PracticeMultipleChoiceIntent, PracticeMultipleChoiceState, PracticeMultipleChoiceEffect> {
    override fun reduce(
        state: PracticeMultipleChoiceState,
        intent: PracticeMultipleChoiceIntent,
    ): Pair<PracticeMultipleChoiceState, PracticeMultipleChoiceEffect?> = when (intent) {
        PracticeMultipleChoiceIntent.Opened ->
            state.copy(status = PracticeMultipleChoiceStatus.Loading) to null

        is PracticeMultipleChoiceIntent.DeckLoadSucceeded ->
            deckReady(intent.deck) to null

        is PracticeMultipleChoiceIntent.DeckLoadFailed ->
            state.copy(status = PracticeMultipleChoiceStatus.Error(intent.error)) to null

        is PracticeMultipleChoiceIntent.OptionSelected ->
            updateReady(state) { content ->
                if (content.pageApplied) return@updateReady content
                content.copy(
                    questions = content.questions.map { question ->
                        if (question.wordId == intent.wordId) {
                            question.copy(selectedOption = intent.option)
                        } else {
                            question
                        }
                    },
                )
            } to null

        PracticeMultipleChoiceIntent.ApplyClicked ->
            updateReady(state) { content ->
                if (content.pageApplied) return@updateReady content
                val pageIds = content.pageQuestions().map { it.wordId }.toSet()
                content.copy(
                    pageApplied = true,
                    questions = content.questions.map { question ->
                        if (question.wordId !in pageIds) {
                            question
                        } else {
                            question.copy(outcome = question.gradedOutcome())
                        }
                    },
                )
            } to null

        PracticeMultipleChoiceIntent.NextPageClicked ->
            updateReady(state) { content ->
                if (!content.pageApplied || content.isLastPage()) {
                    content
                } else {
                    content.copy(
                        pageIndex = content.pageIndex + 1,
                        pageApplied = false,
                    )
                }
            } to null

        PracticeMultipleChoiceIntent.FinishClicked -> state to null

        PracticeMultipleChoiceIntent.ResultSaveSucceeded ->
            state to PracticeMultipleChoiceEffect.NavigateToResult

        PracticeMultipleChoiceIntent.BackClicked -> {
            val ready = state.status as? PracticeMultipleChoiceStatus.Ready
            val content = ready?.content
            if (content == null || content.pageIndex == 0) {
                state to PracticeMultipleChoiceEffect.NavigateBack
            } else {
                val newIndex = content.pageIndex - 1
                updateReady(state) {
                    it.copy(
                        pageIndex = newIndex,
                        pageApplied = it.pageHasOutcomes(newIndex),
                    )
                } to null
            }
        }
    }

    private fun deckReady(deck: PracticeDeck): PracticeMultipleChoiceState {
        if (deck.challengeMode != PracticeChallengeMode.MultipleChoice || deck.multipleChoiceItems.isEmpty()) {
            return PracticeMultipleChoiceState(
                status = PracticeMultipleChoiceStatus.Error(
                    if (deck.multipleChoiceItems.isEmpty() && deck.prompts.isEmpty()) {
                        PracticeGameplayError.EmptyDeck
                    } else {
                        PracticeGameplayError.LoadFailed
                    },
                ),
            )
        }
        return PracticeMultipleChoiceState(
            status = PracticeMultipleChoiceStatus.Ready(
                content = PracticeMultipleChoiceReadyContent(
                    languageDirection = deck.languageDirection,
                    questions = deck.multipleChoiceItems.map { item ->
                        PracticeMultipleChoiceQuestion(
                            wordId = item.prompt.wordId,
                            promptText = item.prompt.promptText,
                            answerText = item.prompt.answerText,
                            options = item.options,
                        )
                    },
                ),
            ),
        )
    }

    private fun updateReady(
        state: PracticeMultipleChoiceState,
        transform: (PracticeMultipleChoiceReadyContent) -> PracticeMultipleChoiceReadyContent,
    ): PracticeMultipleChoiceState {
        val ready = state.status as? PracticeMultipleChoiceStatus.Ready ?: return state
        return state.copy(status = PracticeMultipleChoiceStatus.Ready(transform(ready.content)))
    }
}

internal fun PracticeMultipleChoiceReadyContent.pageQuestions(
    index: Int = pageIndex,
): List<PracticeMultipleChoiceQuestion> {
    val start = index * WordPracticeDimens.PRACTICE_MC_PAGE_SIZE
    return questions.drop(start).take(WordPracticeDimens.PRACTICE_MC_PAGE_SIZE)
}

internal fun PracticeMultipleChoiceReadyContent.pageHasOutcomes(index: Int): Boolean =
    pageQuestions(index).isNotEmpty() && pageQuestions(index).all { it.outcome != null }

internal fun PracticeMultipleChoiceReadyContent.isLastPage(): Boolean {
    val start = pageIndex * WordPracticeDimens.PRACTICE_MC_PAGE_SIZE
    return start + pageQuestions().size >= questions.size
}

internal fun PracticeMultipleChoiceReadyContent.progressCurrent(): Int {
    val shown = ((pageIndex + 1) * WordPracticeDimens.PRACTICE_MC_PAGE_SIZE)
        .coerceAtMost(questions.size)
    return shown
}

private fun PracticeMultipleChoiceQuestion.gradedOutcome(): PracticeAnswerOutcome {
    val selected = selectedOption ?: return PracticeAnswerOutcome.NotAnswered
    return if (answersMatch(selected, answerText)) {
        PracticeAnswerOutcome.Correct
    } else {
        PracticeAnswerOutcome.Wrong
    }
}
