package com.example.wordpracticeapp.presentation.register.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.auth.AuthError
import com.example.wordpracticeapp.domain.auth.PasswordPolicy

class RegisterReducer : Reducer<RegisterIntent, RegisterState, RegisterEffect> {
    override fun reduce(
        state: RegisterState,
        intent: RegisterIntent,
    ): Pair<RegisterState, RegisterEffect?> = when (intent) {
        RegisterIntent.Opened -> state.copy(
            status = RegisterStatus.Loading,
            email = "",
            password = "",
            confirmPassword = "",
            showPassword = false,
        ) to null

        is RegisterIntent.UiLanguageLoaded -> state.copy(
            uiLanguage = intent.language,
            status = RegisterStatus.Ready(),
        ) to null

        is RegisterIntent.EmailChanged -> {
            if (state.email == intent.email) return state to null
            state.updateWhenReady(
                email = intent.email,
                clearEmailError = true,
            )
        }

        is RegisterIntent.PasswordChanged -> {
            if (state.password == intent.password) return state to null
            state.updateWhenReady(
                password = intent.password,
                clearPasswordError = true,
            )
        }

        is RegisterIntent.ConfirmPasswordChanged -> {
            if (state.confirmPassword == intent.confirmPassword) return state to null
            state.updateWhenReady(
                confirmPassword = intent.confirmPassword,
                clearConfirmPasswordError = true,
            )
        }

        RegisterIntent.ShowPasswordToggled -> state.copy(
            showPassword = !state.showPassword,
        ) to null

        RegisterIntent.CreateAccountClicked -> validateForSubmit(state)

        RegisterIntent.LogInClicked -> state to RegisterEffect.NavigateToLogin

        RegisterIntent.SignUpLoggedIn -> state.copy(
            status = RegisterStatus.Ready(),
        ) to RegisterEffect.NavigateToHome

        RegisterIntent.SignUpEmailConfirmationRequired -> {
            val ready = state.status as? RegisterStatus.Ready ?: return state to null
            state.copy(
                status = ready.copy(
                    submitPhase = RegisterSubmitPhase.Idle,
                    formError = null,
                    showEmailConfirmation = true,
                ),
            ) to null
        }

        is RegisterIntent.SignUpFailed -> {
            val ready = state.status as? RegisterStatus.Ready ?: return state to null
            state.copy(
                status = ready.copy(
                    submitPhase = RegisterSubmitPhase.Failed,
                    formError = intent.error,
                ),
            ) to null
        }
    }

    private fun validateForSubmit(state: RegisterState): Pair<RegisterState, RegisterEffect?> {
        val ready = state.status as? RegisterStatus.Ready ?: return state to null
        if (ready.submitPhase == RegisterSubmitPhase.Submitting || ready.showEmailConfirmation) {
            return state to null
        }

        val emailError = when {
            state.email.isBlank() || !state.email.isValidEmail() ->
                RegisterEmailValidationError.BlankOrInvalid

            else -> null
        }
        val passwordError = when {
            state.password.length < PasswordPolicy.MIN_LENGTH ->
                RegisterPasswordValidationError.TooShort

            else -> null
        }
        val confirmPasswordError = when {
            state.password != state.confirmPassword ->
                RegisterConfirmPasswordValidationError.Mismatch

            else -> null
        }

        if (emailError != null || passwordError != null || confirmPasswordError != null) {
            return state.copy(
                status = ready.copy(
                    submitPhase = RegisterSubmitPhase.Idle,
                    fieldErrors = RegisterFieldErrors(
                        email = emailError,
                        password = passwordError,
                        confirmPassword = confirmPasswordError,
                    ),
                    formError = null,
                    showEmailConfirmation = false,
                ),
            ) to null
        }

        return state.copy(
            status = ready.copy(
                submitPhase = RegisterSubmitPhase.Submitting,
                fieldErrors = RegisterFieldErrors.None,
                formError = null,
                showEmailConfirmation = false,
            ),
        ) to RegisterEffect.SignUp
    }

    private fun RegisterState.updateWhenReady(
        email: String? = null,
        password: String? = null,
        confirmPassword: String? = null,
        clearEmailError: Boolean = false,
        clearPasswordError: Boolean = false,
        clearConfirmPasswordError: Boolean = false,
    ): Pair<RegisterState, RegisterEffect?> {
        val ready = status as? RegisterStatus.Ready ?: return this to null
        return copy(
            email = email ?: this.email,
            password = password ?: this.password,
            confirmPassword = confirmPassword ?: this.confirmPassword,
            status = ready.copy(
                submitPhase = RegisterSubmitPhase.Idle,
                fieldErrors = ready.fieldErrors.copy(
                    email = if (clearEmailError) null else ready.fieldErrors.email,
                    password = if (clearPasswordError) null else ready.fieldErrors.password,
                    confirmPassword = if (clearConfirmPasswordError) {
                        null
                    } else {
                        ready.fieldErrors.confirmPassword
                    },
                ),
                formError = null,
                showEmailConfirmation = false,
            ),
        ) to null
    }

    private fun String.isValidEmail(): Boolean {
        val at = indexOf('@')
        return at > 0 && lastIndexOf('.') > at + 1
    }

}