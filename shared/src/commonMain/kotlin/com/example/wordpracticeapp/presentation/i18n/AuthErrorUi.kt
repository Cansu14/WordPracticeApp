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

    is AuthError.RateLimited -> AuthErrorDisplay(
        formError = strings.loginErrorRateLimited,
    )

    is AuthError.EmailNotConfirmed -> AuthErrorDisplay(
        formError = strings.loginErrorEmailNotConfirmed,
    )

    is AuthError.Unknown -> AuthErrorDisplay(
        formError = strings.loginErrorUnknown,
    )

    is AuthError.EmailTaken -> AuthErrorDisplay(
        formError = strings.loginErrorUnknown,
    )

    is AuthError.WeakPassword -> AuthErrorDisplay(
        formError = strings.loginErrorUnknown,
    )
}

fun AuthError.toRegisterDisplay(strings: UiStrings): AuthErrorDisplay = when (this) {
    is AuthError.EmailTaken -> AuthErrorDisplay(
        formError = strings.registerEmailTakenError,
    )

    is AuthError.WeakPassword -> AuthErrorDisplay(
        passwordError = strings.registerWeakPasswordError,
    )

    is AuthError.Network -> AuthErrorDisplay(
        formError = strings.registerErrorNetwork,
    )

    is AuthError.RateLimited -> AuthErrorDisplay(
        formError = strings.registerErrorRateLimited,
    )

    is AuthError.EmailNotConfirmed -> AuthErrorDisplay(
        formError = strings.loginErrorEmailNotConfirmed,
    )

    is AuthError.InvalidCredentials,
    is AuthError.Unknown,
    -> AuthErrorDisplay(
        formError = strings.registerErrorUnknown,
    )
}