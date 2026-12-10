package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.presentation.login.viewmodel.LoginEmailValidationError
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginFieldErrors
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginPasswordValidationError

fun LoginEmailValidationError.toDisplay(strings: UiStrings): String = when (this) {
    LoginEmailValidationError.Blank -> strings.loginEmptyEmailError
    LoginEmailValidationError.Invalid -> strings.loginInvalidEmailError
}

fun LoginPasswordValidationError.toDisplay(strings: UiStrings): String = when (this) {
    LoginPasswordValidationError.Blank -> strings.loginEmptyPasswordError
    LoginPasswordValidationError.TooShort -> strings.loginPasswordTooShortError
}

fun LoginFieldErrors.emailErrorText(strings: UiStrings): String? =
    email?.toDisplay(strings)

fun LoginFieldErrors.passwordErrorText(strings: UiStrings): String? =
    password?.toDisplay(strings)