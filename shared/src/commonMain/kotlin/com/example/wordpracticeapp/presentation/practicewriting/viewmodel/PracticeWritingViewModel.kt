package com.example.wordpracticeapp.presentation.practicewriting.viewmodel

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

class PracticeWritingViewModel(
    private val getPendingPracticeDeck: GetPendingPracticeDeckUseCaseImpl,
    private val recordPracticeAnswers: RecordPracticeAnswersUseCaseImpl,
    private val finishPracticeSession: FinishPracticeSessionUseCaseImpl,
    reducer: PracticeWritingReducer,
) : BaseViewModel<PracticeWritingIntent, PracticeWritingState, PracticeWritingEffect>(
    initialState = PracticeWritingState(),
    reducer = reducer,
) {
    override fun sendIntent(event: PracticeWritingIntent) {
        when (event) {
            PracticeWritingIntent.Opened -> {
                super.sendIntent(event)
                loadDeck()
            }

            PracticeWritingIntent.CheckClicked -> {
                val before = state.value.status as? PracticeWritingStatus.Ready
                super.sendIntent(event)
                val after = state.value.status as? PracticeWritingStatus.Ready
                // Reducer no-ops if already graded; only record when grading happened now.
                if (before?.content?.graded != true && after?.content?.graded == true) {
                    recordCheckedAnswer()
                }
            }

            PracticeWritingIntent.NextClicked -> {
                val before = state.value.status as? PracticeWritingStatus.Ready
                val shouldFinish = before != null &&
                    before.content.isLastQuestion &&
                    (before.content.graded || before.content.usedFullHint)
                super.sendIntent(event)
                if (shouldFinish) sendIntent(PracticeWritingIntent.FinishClicked)
            }

            PracticeWritingIntent.FinishClicked -> {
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
                        sendIntent(PracticeWritingIntent.DeckLoadFailed(PracticeGameplayError.EmptyDeck))
                    } else {
                        sendIntent(PracticeWritingIntent.DeckLoadSucceeded(deck))
                    }
                }
                .onFailure {
                    sendIntent(PracticeWritingIntent.DeckLoadFailed(PracticeGameplayError.LoadFailed))
                }
        }
    }

    private fun recordCheckedAnswer() {
        val ready = state.value.status as? PracticeWritingStatus.Ready ?: return
        if (!ready.content.graded) return
        val outcome = ready.content.latestOutcome() ?: return
        val correct = if (outcome == PracticeAnswerOutcome.Correct) 1 else 0
        val wrong = if (outcome == PracticeAnswerOutcome.Wrong) 1 else 0
        val masteryGrades = when (outcome) {
            PracticeAnswerOutcome.Correct -> listOf(
                WordMasteryGrade(ready.content.currentQuestion.wordId, correct = true),
            )
            PracticeAnswerOutcome.Wrong -> listOf(
                WordMasteryGrade(ready.content.currentQuestion.wordId, correct = false),
            )
            PracticeAnswerOutcome.NotAnswered -> emptyList()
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
        val ready = state.value.status as? PracticeWritingStatus.Ready ?: return
        viewModelScope.launch {
            val content = ready.content
            val outcomes = buildList {
                addAll(content.outcomes)
                repeat((content.questions.size - content.outcomes.size).coerceAtLeast(0)) {
                    add(PracticeAnswerOutcome.NotAnswered)
                }
            }
            val result = scoredPracticeResult(
                challengeMode = PracticeChallengeMode.Writing,
                outcomes = outcomes,
            )
            runCatching { finishPracticeSession(result).first() }
                .onSuccess { sendIntent(PracticeWritingIntent.ResultSaveSucceeded) }
        }
    }
}
