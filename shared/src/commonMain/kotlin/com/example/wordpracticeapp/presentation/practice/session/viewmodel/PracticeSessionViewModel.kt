package com.example.wordpracticeapp.presentation.practice.session.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.practice.BuildPracticeDeckUseCaseImpl
import com.example.wordpracticeapp.domain.practice.ClearPendingPracticeSessionLaunchUseCaseImpl
import com.example.wordpracticeapp.domain.practice.GetPendingPracticeSessionLaunchUseCaseImpl
import com.example.wordpracticeapp.domain.practice.SavePendingPracticeDeckUseCaseImpl
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class PracticeSessionViewModel(
    private val getPendingPracticeSessionLaunch: GetPendingPracticeSessionLaunchUseCaseImpl,
    private val clearPendingPracticeSessionLaunch: ClearPendingPracticeSessionLaunchUseCaseImpl,
    private val buildPracticeDeck: BuildPracticeDeckUseCaseImpl,
    private val savePendingPracticeDeck: SavePendingPracticeDeckUseCaseImpl,
    reducer: PracticeSessionReducer,
) : BaseViewModel<PracticeSessionIntent, PracticeSessionState, PracticeSessionEffect>(
    initialState = PracticeSessionState(),
    reducer = reducer,
) {
    override fun sendIntent(event: PracticeSessionIntent) {
        when (event) {
            PracticeSessionIntent.Opened -> {
                super.sendIntent(event)
                prepareDeck()
            }

            PracticeSessionIntent.BackClicked -> {
                viewModelScope.launch {
                    clearPendingPracticeSessionLaunch(Unit).first()
                    super.sendIntent(event)
                }
            }

            else -> super.sendIntent(event)
        }
    }

    private fun prepareDeck() {
        viewModelScope.launch {
            runCatching {
                val launch = getPendingPracticeSessionLaunch(Unit).first()
                    ?: error("missing launch")
                sendIntent(
                    PracticeSessionIntent.LoadingModeResolved(launch.sessionConfig.challengeMode),
                )
                val deck = buildPracticeDeck(launch).first()
                if (deck.prompts.isEmpty()) {
                    sendIntent(PracticeSessionIntent.DeckEmpty)
                } else {
                    savePendingPracticeDeck(deck).first()
                    sendIntent(PracticeSessionIntent.DeckReady(deck.challengeMode))
                }
            }.onFailure {
                sendIntent(PracticeSessionIntent.LaunchLoadFailed)
            }
        }
    }
}
