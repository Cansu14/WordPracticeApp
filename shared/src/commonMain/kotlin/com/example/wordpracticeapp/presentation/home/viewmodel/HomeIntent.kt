package com.example.wordpracticeapp.presentation.home.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
sealed class HomeIntent : Reducer.Intent {
    data object Opened : HomeIntent()

    data object StartPracticeClicked : HomeIntent()
}