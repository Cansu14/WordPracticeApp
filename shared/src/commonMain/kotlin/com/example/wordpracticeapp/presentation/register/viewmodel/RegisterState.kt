package com.example.wordpracticeapp.presentation.register.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.language.UiLanguage

@Immutable
data class RegisterState(
    val status: RegisterStatus = RegisterStatus.Loading,
    val uiLanguage: UiLanguage = UiLanguage.English,
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val showPassword: Boolean = false,
) : Reducer.State