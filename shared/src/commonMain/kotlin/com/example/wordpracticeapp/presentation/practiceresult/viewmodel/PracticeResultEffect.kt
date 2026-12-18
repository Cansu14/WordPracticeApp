package com.example.wordpracticeapp.presentation.practiceresult.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

sealed interface PracticeResultEffect : Reducer.Effect {
    data object NavigateRestart : PracticeResultEffect

    data object NavigateToPracticeTab : PracticeResultEffect
}
