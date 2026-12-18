package com.example.wordpracticeapp.presentation.register.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.language.UiLanguage

@Immutable
data class RegisterState(
    val status: RegisterStatus = RegisterStatus.Ready(),
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val showPassword: Boolean = false,
    val uiLanguage: UiLanguage = UiLanguage.English,
) : Reducer.State