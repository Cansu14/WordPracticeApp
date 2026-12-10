package com.example.wordpracticeapp.presentation.register.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
sealed class RegisterEffect : Reducer.Effect {
    data object NavigateToLogin : RegisterEffect()

    data object NavigateToHome : RegisterEffect()

    data object SignUp : RegisterEffect()
}