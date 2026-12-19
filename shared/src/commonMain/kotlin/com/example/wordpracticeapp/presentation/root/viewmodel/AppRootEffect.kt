package com.example.wordpracticeapp.presentation.root.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
sealed class AppRootEffect : Reducer.Effect {
    data object NavigateToHome : AppRootEffect()
}