package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterConfirmPasswordValidationError
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterEmailValidationError
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterFieldErrors
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterPasswordValidationError

fun RegisterEmailValidationError.toDisplay(strings: UiStrings): String = when (this) {
    RegisterEmailValidationError.BlankOrInvalid -> strings.registerInvalidEmailError
}

fun RegisterPasswordValidationError.toDisplay(strings: UiStrings): String = when (this) {
    RegisterPasswordValidationError.TooShort -> strings.registerPasswordTooShortError
}

fun RegisterConfirmPasswordValidationError.toDisplay(strings: UiStrings): String = when (this) {
    RegisterConfirmPasswordValidationError.Mismatch -> strings.registerPasswordsMismatchError
}

fun RegisterFieldErrors.emailErrorText(strings: UiStrings): String? =
    email?.toDisplay(strings)

fun RegisterFieldErrors.passwordErrorText(strings: UiStrings): String? =
    password?.toDisplay(strings)

fun RegisterFieldErrors.confirmPasswordErrorText(strings: UiStrings): String? =
    confirmPassword?.toDisplay(strings)