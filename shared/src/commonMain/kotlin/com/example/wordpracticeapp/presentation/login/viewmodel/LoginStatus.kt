package com.example.wordpracticeapp.presentation.login.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.auth.AuthError

@Immutable
sealed interface LoginStatus {
    data object Loading : LoginStatus

    data class Ready(
        val submitPhase: LoginSubmitPhase = LoginSubmitPhase.Idle,
        val fieldErrors: LoginFieldErrors = LoginFieldErrors.None,
        val formError: AuthError? = null,
    ) : LoginStatus
}

enum class LoginSubmitPhase {
    Idle,
    Submitting,
    Failed,
}

enum class LoginEmailValidationError {
    Blank,
    Invalid,
}

enum class LoginPasswordValidationError {
    Blank,
    TooShort,
}

@Immutable
data class LoginFieldErrors(
    val email: LoginEmailValidationError? = null,
    val password: LoginPasswordValidationError? = null,
) {
    companion object {
        val None = LoginFieldErrors()
    }
}