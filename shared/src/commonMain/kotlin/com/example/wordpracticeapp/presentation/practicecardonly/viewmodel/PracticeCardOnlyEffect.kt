package com.example.wordpracticeapp.presentation.practicecardonly.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

sealed interface PracticeCardOnlyEffect : Reducer.Effect {
    data object NavigateBack : PracticeCardOnlyEffect

    data object NavigateToResult : PracticeCardOnlyEffect
}
