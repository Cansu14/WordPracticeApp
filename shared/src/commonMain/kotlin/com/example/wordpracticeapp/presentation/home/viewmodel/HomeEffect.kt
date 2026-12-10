package com.example.wordpracticeapp.presentation.home.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
@Immutable
sealed class HomeEffect : Reducer.Effect {
    data object NavigateToPractice : HomeEffect()

    data object NavigateToWords : HomeEffect()

    data object NavigateToProfile : HomeEffect()
}