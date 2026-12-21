package com.example.wordpracticeapp.presentation.practicecardonly.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.practice.FinishPracticeSessionUseCaseImpl
import com.example.wordpracticeapp.domain.practice.GetPendingPracticeDeckUseCaseImpl
import com.example.wordpracticeapp.domain.practice.PracticeSessionResult
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class PracticeCardOnlyViewModel(
    private val getPendingPracticeDeck: GetPendingPracticeDeckUseCaseImpl,
    private val finishPracticeSession: FinishPracticeSessionUseCaseImpl,
    reducer: PracticeCardOnlyReducer,
) : BaseViewModel<PracticeCardOnlyIntent, PracticeCardOnlyState, PracticeCardOnlyEffect>(
    initialState = PracticeCardOnlyState(),
    reducer = reducer,
) {
    override fun sendIntent(event: PracticeCardOnlyIntent) {
        when (event) {
            PracticeCardOnlyIntent.Opened -> {
                super.sendIntent(event)
                loadDeck()
            }

            PracticeCardOnlyIntent.FinishClicked -> {
                super.sendIntent(event)
                // Guard: only submit when the user has reached the last page.
                val ready = state.value.status as? PracticeCardOnlyStatus.Ready ?: return
                if (!ready.content.isLastPage()) return
                viewModelScope.launch {
                    val result = PracticeSessionResult.CardOnlySummary(
                        cardsPracticed = ready.content.cards.size,
                    )
                    runCatching { finishPracticeSession(result).first() }
                        .onSuccess { sendIntent(PracticeCardOnlyIntent.ResultSaveSucceeded) }
                }
            }

            else -> super.sendIntent(event)
        }
    }

    private fun loadDeck() {
        viewModelScope.launch {
            runCatching { getPendingPracticeDeck(Unit).first() }
                .onSuccess { deck ->
                    if (deck == null || deck.prompts.isEmpty()) {
                        sendIntent(PracticeCardOnlyIntent.DeckLoadFailed(PracticeGameplayError.EmptyDeck))
                    } else {
                        sendIntent(PracticeCardOnlyIntent.DeckLoadSucceeded(deck))
                    }
                }
                .onFailure {
                    sendIntent(PracticeCardOnlyIntent.DeckLoadFailed(PracticeGameplayError.LoadFailed))
                }
        }
    }
}
