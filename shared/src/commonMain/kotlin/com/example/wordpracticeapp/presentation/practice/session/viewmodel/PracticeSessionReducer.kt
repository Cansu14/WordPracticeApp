package com.example.wordpracticeapp.presentation.practice.session.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

class PracticeSessionReducer : Reducer<PracticeSessionIntent, PracticeSessionState, PracticeSessionEffect> {
    override fun reduce(
        state: PracticeSessionState,
        intent: PracticeSessionIntent,
    ): Pair<PracticeSessionState, PracticeSessionEffect?> = when (intent) {
        PracticeSessionIntent.Opened ->
            state.copy(status = PracticeSessionStatus.Loading()) to null

        is PracticeSessionIntent.LoadingModeResolved ->
            state.copy(status = PracticeSessionStatus.Loading(intent.challengeMode)) to null

        is PracticeSessionIntent.DeckReady ->
            state.copy(status = PracticeSessionStatus.Loading(intent.challengeMode)) to
                PracticeSessionEffect.NavigateToGameplay(intent.challengeMode)

        PracticeSessionIntent.DeckEmpty -> state.copy(status = PracticeSessionStatus.EmptyDeck) to null

        PracticeSessionIntent.LaunchLoadFailed -> state.copy(
            status = PracticeSessionStatus.LaunchLoadFailed,
        ) to null

        PracticeSessionIntent.BackClicked -> state to PracticeSessionEffect.NavigateBack
    }
}
