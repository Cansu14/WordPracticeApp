package com.example.wordpracticeapp.presentation.home.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab

@Immutable
sealed class HomeEffect : Reducer.Effect {
    data object NavigateToPractice : HomeEffect()

    data object NavigateToWords : HomeEffect()

    data object NavigateToProfile : HomeEffect()

    data class NavigateToMainTab(val tab: WordPracticeMainTab) : HomeEffect()
}