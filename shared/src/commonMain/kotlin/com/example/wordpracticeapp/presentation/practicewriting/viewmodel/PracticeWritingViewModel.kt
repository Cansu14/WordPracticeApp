package com.example.wordpracticeapp.presentation.practicewriting.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.practice.FinishPracticeSessionUseCaseImpl
import com.example.wordpracticeapp.domain.practice.GetPendingPracticeDeckUseCaseImpl
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.RecordPracticeAnswersParams
import com.example.wordpracticeapp.domain.practice.RecordPracticeAnswersUseCaseImpl
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeAnswerOutcome
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import com.example.wordpracticeapp.presentation.practice.gameplay.scoredPracticeResult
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
                if (before?.content?.graded == true || before?.content?.usedFullHint == true) {
                    return
                }
                super.sendIntent(event)
                recordCheckedAnswer()
            }

            PracticeWritingIntent.NextClicked -> {
                val ready = state.value.status as? PracticeWritingStatus.Ready
                val finishAfter = ready?.content?.isLastQuestion == true &&
                    (ready.content.graded || ready.content.usedFullHint)
                super.sendIntent(event)
                if (finishAfter) finishPractice()
            }

            PracticeWritingIntent.FinishClicked -> finishPractice()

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
        viewModelScope.launch {
            runCatching {
                recordPracticeAnswers(
                    RecordPracticeAnswersParams(
                        correctCount = correct,
                        wrongCount = wrong,
                    ),
                ).first()
            }
        }
    }

    private fun finishPractice() {
        val ready = state.value.status as? PracticeWritingStatus.Ready ?: return
        super.sendIntent(PracticeWritingIntent.FinishClicked)
        viewModelScope.launch {
            val content = (state.value.status as? PracticeWritingStatus.Ready)?.content ?: ready.content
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
