package com.example.wordpracticeapp.presentation.register.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
@Immutable
data class RegisterState(
    val status: RegisterStatus = RegisterStatus.Ready(),
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val showPassword: Boolean = false,
) : Reducer.State