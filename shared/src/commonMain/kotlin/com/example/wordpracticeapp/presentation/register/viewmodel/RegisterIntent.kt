package com.example.wordpracticeapp.presentation.register.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.auth.AuthError
import com.example.wordpracticeapp.domain.language.UiLanguage

@Immutable
sealed class RegisterIntent : Reducer.Intent {
    data object Opened : RegisterIntent()

    data class UiLanguageLoaded(val language: UiLanguage) : RegisterIntent()

    data class EmailChanged(val email: String) : RegisterIntent()

    data class PasswordChanged(val password: String) : RegisterIntent()

    data class ConfirmPasswordChanged(val confirmPassword: String) : RegisterIntent()

    data object ShowPasswordToggled : RegisterIntent()

    data object CreateAccountClicked : RegisterIntent()

    data object LogInClicked : RegisterIntent()

    data object SignUpLoggedIn : RegisterIntent()

    data object SignUpEmailConfirmationRequired : RegisterIntent()

    data class SignUpFailed(val error: AuthError) : RegisterIntent()
}