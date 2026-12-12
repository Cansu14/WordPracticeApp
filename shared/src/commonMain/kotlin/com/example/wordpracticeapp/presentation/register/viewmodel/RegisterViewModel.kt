package com.example.wordpracticeapp.presentation.register.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.auth.AuthError
import com.example.wordpracticeapp.domain.auth.SignUpResult
import com.example.wordpracticeapp.domain.auth.SignUpUseCaseImpl
import com.example.wordpracticeapp.domain.auth.SignUpUseCaseParams
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val signUp: SignUpUseCaseImpl,
    reducer: RegisterReducer,
    initialState: RegisterState = RegisterState(),
) : BaseViewModel<RegisterIntent, RegisterState, RegisterEffect>(
    initialState,
    reducer,
) {
    override fun sendIntent(event: RegisterIntent) {
        super.sendIntent(event)
        when (event) {
            RegisterIntent.CreateAccountClicked -> submitSignUp()
            else -> Unit
        }
    }

    private fun submitSignUp() {
        val current = state.value
        val ready = current.status as? RegisterStatus.Ready ?: return
        if (ready.submitPhase != RegisterSubmitPhase.Submitting) return

        viewModelScope.launch {
            runCatching {
                signUp(
                    SignUpUseCaseParams(
                        email = current.email.trim(),
                        password = current.password,
                    ),
                ).first()
            }.onSuccess { result ->
                when (result) {
                    is SignUpResult.LoggedIn -> sendIntent(RegisterIntent.SignUpLoggedIn)
                    SignUpResult.EmailConfirmationRequired ->
                        sendIntent(RegisterIntent.SignUpEmailConfirmationRequired)
                }
            }.onFailure { throwable ->
                val error = throwable as? AuthError ?: AuthError.Unknown(throwable)
                sendIntent(RegisterIntent.SignUpFailed(error))
            }
        }
    }
}