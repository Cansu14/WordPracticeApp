package com.example.wordpracticeapp.presentation.register.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.auth.AuthError

@Immutable
sealed interface RegisterStatus {
    data object Loading : RegisterStatus

    data class Ready(
        val submitPhase: RegisterSubmitPhase = RegisterSubmitPhase.Idle,
        val fieldErrors: RegisterFieldErrors = RegisterFieldErrors.None,
        val formError: AuthError? = null,
        val showEmailConfirmation: Boolean = false,
    ) : RegisterStatus
}

enum class RegisterSubmitPhase {
    Idle,
    Submitting,
    Failed,
}

enum class RegisterEmailValidationError {
    BlankOrInvalid,
}

enum class RegisterPasswordValidationError {
    TooShort,
}

enum class RegisterConfirmPasswordValidationError {
    Mismatch,
}

@Immutable
data class RegisterFieldErrors(
    val email: RegisterEmailValidationError? = null,
    val password: RegisterPasswordValidationError? = null,
    val confirmPassword: RegisterConfirmPasswordValidationError? = null,
) {
    companion object {
        val None = RegisterFieldErrors()
    }
}