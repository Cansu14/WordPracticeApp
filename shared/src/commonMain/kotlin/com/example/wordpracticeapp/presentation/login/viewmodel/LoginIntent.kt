package com.example.wordpracticeapp.presentation.login.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.auth.AuthError
import com.example.wordpracticeapp.domain.language.UiLanguage

@Immutable
sealed class LoginIntent : Reducer.Intent {
    data object Opened : LoginIntent()

    data class UiLanguageLoaded(val language: UiLanguage) : LoginIntent()

    data class EmailChanged(val email: String) : LoginIntent()

    data class PasswordChanged(val password: String) : LoginIntent()

    data object ShowPasswordToggled : LoginIntent()

    data object LogInClicked : LoginIntent()

    data object ForgotPasswordClicked : LoginIntent()

    data object CreateAccountClicked : LoginIntent()

    data object SignInSucceeded : LoginIntent()

    data class SignInFailed(val error: AuthError) : LoginIntent()
}