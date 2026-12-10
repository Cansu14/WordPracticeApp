package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.auth.AuthError

data class AuthErrorDisplay(
    val emailError: String? = null,
    val passwordError: String? = null,
    val formError: String? = null,
)

fun AuthError.toLoginDisplay(strings: UiStrings): AuthErrorDisplay = when (this) {
    is AuthError.InvalidCredentials -> AuthErrorDisplay(
        formError = strings.loginErrorInvalidCredentials,
    )

    is AuthError.Network -> AuthErrorDisplay(
        formError = strings.loginErrorNetwork,
    )

    is AuthError.Unknown,
    is AuthError.EmailTaken,
    is AuthError.WeakPassword,
    -> AuthErrorDisplay(
        formError = strings.loginErrorUnknown,
    )
}