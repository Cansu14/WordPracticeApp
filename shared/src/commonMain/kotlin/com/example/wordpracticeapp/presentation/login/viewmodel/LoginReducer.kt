package com.example.wordpracticeapp.presentation.login.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.auth.AuthError

class LoginReducer : Reducer<LoginIntent, LoginState, LoginEffect> {
    override fun reduce(
        state: LoginState,
        intent: LoginIntent,
    ): Pair<LoginState, LoginEffect?> = when (intent) {
        LoginIntent.Opened -> state.copy(
            status = LoginStatus.Loading,
            email = "",
            password = "",
            showPassword = false,
        ) to null

        is LoginIntent.UiLanguageLoaded -> state.copy(
            uiLanguage = intent.language,
            status = LoginStatus.Ready(),
        ) to null

        is LoginIntent.EmailChanged -> {
            if (state.email == intent.email) return state to null
            state.updateWhenReady(
                email = intent.email,
                clearEmailError = true,
            )
        }

        is LoginIntent.PasswordChanged -> {
            if (state.password == intent.password) return state to null
            state.updateWhenReady(
                password = intent.password,
                clearPasswordError = true,
            )
        }

        LoginIntent.ShowPasswordToggled -> state.copy(
            showPassword = !state.showPassword,
        ) to null

        LoginIntent.LogInClicked -> validateForSubmit(state)

        LoginIntent.ForgotPasswordClicked -> state to LoginEffect.NavigateToForgotPassword

        LoginIntent.CreateAccountClicked -> state to LoginEffect.NavigateToRegister

        LoginIntent.SignInSucceeded -> state.copy(
            status = LoginStatus.Ready(),
        ) to LoginEffect.NavigateToHome

        is LoginIntent.SignInFailed -> {
            val ready = state.status as? LoginStatus.Ready ?: return state to null
            state.copy(
                status = ready.copy(
                    submitPhase = LoginSubmitPhase.Failed,
                    formError = intent.error,
                ),
            ) to null
        }
    }

    private fun validateForSubmit(state: LoginState): Pair<LoginState, LoginEffect?> {
        val ready = state.status as? LoginStatus.Ready ?: return state to null
        if (ready.submitPhase == LoginSubmitPhase.Submitting) {
            return state to null
        }

        val emailError = when {
            state.email.isBlank() -> LoginEmailValidationError.Blank
            !state.email.isValidEmail() -> LoginEmailValidationError.Invalid
            else -> null
        }
        val passwordError = when {
            state.password.isBlank() -> LoginPasswordValidationError.Blank
            state.password.length < MIN_PASSWORD_LENGTH -> LoginPasswordValidationError.TooShort
            else -> null
        }

        if (emailError != null || passwordError != null) {
            return state.copy(
                status = ready.copy(
                    submitPhase = LoginSubmitPhase.Idle,
                    fieldErrors = LoginFieldErrors(
                        email = emailError,
                        password = passwordError,
                    ),
                    formError = null,
                ),
            ) to null
        }

        return state.copy(
            status = ready.copy(
                submitPhase = LoginSubmitPhase.Submitting,
                fieldErrors = LoginFieldErrors.None,
                formError = null,
            ),
        ) to LoginEffect.SignIn
    }

    private fun LoginState.updateWhenReady(
        email: String? = null,
        password: String? = null,
        clearEmailError: Boolean = false,
        clearPasswordError: Boolean = false,
    ): Pair<LoginState, LoginEffect?> {
        val ready = status as? LoginStatus.Ready ?: return this to null
        return copy(
            email = email ?: this.email,
            password = password ?: this.password,
            status = ready.copy(
                submitPhase = LoginSubmitPhase.Idle,
                fieldErrors = ready.fieldErrors.copy(
                    email = if (clearEmailError) null else ready.fieldErrors.email,
                    password = if (clearPasswordError) null else ready.fieldErrors.password,
                ),
                formError = null,
            ),
        ) to null
    }

    private fun String.isValidEmail(): Boolean {
        val at = indexOf('@')
        return at > 0 && lastIndexOf('.') > at + 1
    }

    private companion object {
        const val MIN_PASSWORD_LENGTH = 6
    }
}