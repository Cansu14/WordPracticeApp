package com.example.wordpracticeapp.presentation.login.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.language.UiLanguage

@Immutable
data class LoginState(
    val status: LoginStatus = LoginStatus.Ready(),
    val email: String = "",
    val password: String = "",
    val showPassword: Boolean = false,
    val uiLanguage: UiLanguage = UiLanguage.English,
) : Reducer.State