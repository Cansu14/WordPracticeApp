package com.example.wordpracticeapp.presentation.login.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.auth.AuthError
import com.example.wordpracticeapp.domain.auth.SignInUseCaseImpl
import com.example.wordpracticeapp.domain.auth.SignInUseCaseParams
import com.example.wordpracticeapp.domain.language.GetUiLanguageUseCaseImpl
import com.example.wordpracticeapp.domain.language.UiLanguage
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class LoginViewModel(
    private val getUiLanguage: GetUiLanguageUseCaseImpl,
    private val signIn: SignInUseCaseImpl,
    reducer: LoginReducer,
    initialState: LoginState = LoginState(),
) : BaseViewModel<LoginIntent, LoginState, LoginEffect>(
    initialState,
    reducer,
) {
    override fun sendIntent(event: LoginIntent) {
        super.sendIntent(event)
        when (event) {
            LoginIntent.Opened -> loadUiLanguage()
            LoginIntent.LogInClicked -> performSignIn()
            else -> Unit
        }
    }

    private fun loadUiLanguage() {
        viewModelScope.launch {
            val language = runCatching { getUiLanguage(Unit).first() }
                .getOrNull()
                ?: UiLanguage.English
            sendIntent(LoginIntent.UiLanguageLoaded(language))
        }
    }

    private fun performSignIn() {
        val current = state.value
        val ready = current.status as? LoginStatus.Ready ?: return
        if (ready.submitPhase != LoginSubmitPhase.Submitting) return

        viewModelScope.launch {
            runCatching {
                signIn(
                    SignInUseCaseParams(
                        email = current.email.trim(),
                        password = current.password,
                    ),
                ).first()
            }.onSuccess {
                sendIntent(LoginIntent.SignInSucceeded)
            }.onFailure { throwable ->
                val error = throwable as? AuthError ?: AuthError.Unknown(throwable)
                sendIntent(LoginIntent.SignInFailed(error))
            }
        }
    }
}
