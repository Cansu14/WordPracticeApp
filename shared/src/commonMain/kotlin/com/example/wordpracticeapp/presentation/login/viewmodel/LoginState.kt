package com.example.wordpracticeapp.presentation.login.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
@Immutable
data class LoginState(
    val status: LoginStatus = LoginStatus.Ready(),
    val email: String = "",
    val password: String = "",
    val showPassword: Boolean = false,
) : Reducer.State