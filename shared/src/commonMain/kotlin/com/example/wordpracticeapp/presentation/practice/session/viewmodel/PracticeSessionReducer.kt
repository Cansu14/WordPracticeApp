package com.example.wordpracticeapp.presentation.practice.session.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

class PracticeSessionReducer : Reducer<PracticeSessionIntent, PracticeSessionState, PracticeSessionEffect> {
    override fun reduce(
        state: PracticeSessionState,
        intent: PracticeSessionIntent,
    ): Pair<PracticeSessionState, PracticeSessionEffect?> = when (intent) {
        PracticeSessionIntent.Opened -> state.copy(status = PracticeSessionStatus.Loading) to null

        is PracticeSessionIntent.LaunchLoadSucceeded -> state.copy(
            status = PracticeSessionStatus.Ready(launch = intent.launch),
        ) to null

        PracticeSessionIntent.LaunchLoadFailed -> state.copy(
            status = PracticeSessionStatus.LaunchLoadFailed,
        ) to null

        PracticeSessionIntent.BackClicked -> state to PracticeSessionEffect.NavigateBack
    }
}