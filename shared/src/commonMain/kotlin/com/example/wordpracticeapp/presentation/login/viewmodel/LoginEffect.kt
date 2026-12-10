package com.example.wordpracticeapp.presentation.login.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
sealed class LoginEffect : Reducer.Effect {
    data object NavigateToHome : LoginEffect()

    data object NavigateToRegister : LoginEffect()

    data object NavigateToForgotPassword : LoginEffect()

    data object SignIn : LoginEffect()
}