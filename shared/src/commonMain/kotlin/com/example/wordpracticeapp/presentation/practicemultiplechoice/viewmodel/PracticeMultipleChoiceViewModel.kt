package com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.mastery.WordMasteryGrade
import com.example.wordpracticeapp.domain.practice.FinishPracticeSessionUseCaseImpl
import com.example.wordpracticeapp.domain.practice.GetPendingPracticeDeckUseCaseImpl
import com.example.wordpracticeapp.domain.practice.PracticeAnswerOutcome
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.RecordPracticeAnswersParams
import com.example.wordpracticeapp.domain.practice.RecordPracticeAnswersUseCaseImpl
import com.example.wordpracticeapp.domain.practice.scoredPracticeResult
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class PracticeMultipleChoiceViewModel(
    private val getPendingPracticeDeck: GetPendingPracticeDeckUseCaseImpl,
    private val recordPracticeAnswers: RecordPracticeAnswersUseCaseImpl,
    private val finishPracticeSession: FinishPracticeSessionUseCaseImpl,
    reducer: PracticeMultipleChoiceReducer,
) : BaseViewModel<PracticeMultipleChoiceIntent, PracticeMultipleChoiceState, PracticeMultipleChoiceEffect>(
    initialState = PracticeMultipleChoiceState(),
    reducer = reducer,
) {
    override fun sendIntent(event: PracticeMultipleChoiceIntent) {
        when (event) {
            PracticeMultipleChoiceIntent.Opened -> {
                super.sendIntent(event)
                loadDeck()
            }

            PracticeMultipleChoiceIntent.ApplyClicked -> {
                // Reducer no-ops if pageApplied == true; use before/after to detect real application.
                val before = (state.value.status as? PracticeMultipleChoiceStatus.Ready)?.content?.pageApplied == true
                super.sendIntent(event)
                val after = (state.value.status as? PracticeMultipleChoiceStatus.Ready)?.content?.pageApplied == true
                if (!before && after) recordCheckedPageAnswers()
            }

            PracticeMultipleChoiceIntent.FinishClicked -> {
                super.sendIntent(event)
                doFinishPracticeAsync()
            }

            else -> super.sendIntent(event)
        }
    }

    private fun loadDeck() {
        viewModelScope.launch {
            runCatching { getPendingPracticeDeck(Unit).first() }
                .onSuccess { deck ->
                    if (deck == null || deck.prompts.isEmpty()) {
                        sendIntent(
                            PracticeMultipleChoiceIntent.DeckLoadFailed(PracticeGameplayError.EmptyDeck),
                        )
                    } else {
                        sendIntent(PracticeMultipleChoiceIntent.DeckLoadSucceeded(deck))
                    }
                }
                .onFailure {
                    sendIntent(
                        PracticeMultipleChoiceIntent.DeckLoadFailed(PracticeGameplayError.LoadFailed),
                    )
                }
        }
    }

    private fun recordCheckedPageAnswers() {
        val ready = state.value.status as? PracticeMultipleChoiceStatus.Ready ?: return
        if (!ready.content.pageApplied) return
        val pageQuestions = ready.content.pageQuestions()
        val pageOutcomes = pageQuestions.mapNotNull { it.outcome }
        val correct = pageOutcomes.count { it == PracticeAnswerOutcome.Correct }
        val wrong = pageOutcomes.count { it == PracticeAnswerOutcome.Wrong }
        val masteryGrades = pageQuestions.mapNotNull { question ->
            when (question.outcome) {
                PracticeAnswerOutcome.Correct -> WordMasteryGrade(question.wordId, correct = true)
                PracticeAnswerOutcome.Wrong -> WordMasteryGrade(question.wordId, correct = false)
                PracticeAnswerOutcome.NotAnswered, null -> null
            }
        }
        viewModelScope.launch {
            runCatching {
                recordPracticeAnswers(
                    RecordPracticeAnswersParams(
                        correctCount = correct,
                        wrongCount = wrong,
                        masteryGrades = masteryGrades,
                    ),
                ).first()
            }
        }
    }

    private fun doFinishPracticeAsync() {
        val ready = state.value.status as? PracticeMultipleChoiceStatus.Ready ?: return
        // Guard: only finish when last page has been applied.
        if (!ready.content.pageApplied || !ready.content.isLastPage()) return
        viewModelScope.launch {
            val outcomes = ready.content.questions.map { question ->
                question.outcome ?: PracticeAnswerOutcome.NotAnswered
            }
            val result = scoredPracticeResult(
                challengeMode = PracticeChallengeMode.MultipleChoice,
                outcomes = outcomes,
            )
            runCatching { finishPracticeSession(result).first() }
                .onSuccess { sendIntent(PracticeMultipleChoiceIntent.ResultSaveSucceeded) }
        }
    }
}
