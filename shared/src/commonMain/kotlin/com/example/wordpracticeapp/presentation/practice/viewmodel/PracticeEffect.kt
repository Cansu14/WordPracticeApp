package com.example.wordpracticeapp.presentation.practice.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeSessionLaunch

sealed interface PracticeEffect : Reducer.Effect {
    data object NavigateToFilterCards : PracticeEffect

    data class NavigateToPracticeSession(val launch: PracticeSessionLaunch) : PracticeEffect
}