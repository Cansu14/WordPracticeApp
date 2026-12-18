package com.example.wordpracticeapp.presentation.practiceresult.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError

class PracticeResultReducer :
    Reducer<PracticeResultIntent, PracticeResultState, PracticeResultEffect> {
    override fun reduce(
        state: PracticeResultState,
        intent: PracticeResultIntent,
    ): Pair<PracticeResultState, PracticeResultEffect?> = when (intent) {
        PracticeResultIntent.Opened ->
            state.copy(status = PracticeResultStatus.Loading) to null

        is PracticeResultIntent.ResultLoadSucceeded ->
            state.copy(status = PracticeResultStatus.Ready(intent.result)) to null

        is PracticeResultIntent.ResultLoadFailed ->
            state.copy(status = PracticeResultStatus.Error(intent.error)) to null

        PracticeResultIntent.RestartClicked ->
            state to PracticeResultEffect.NavigateRestart

        PracticeResultIntent.DoneClicked ->
            state to PracticeResultEffect.NavigateToPracticeTab
    }
}
