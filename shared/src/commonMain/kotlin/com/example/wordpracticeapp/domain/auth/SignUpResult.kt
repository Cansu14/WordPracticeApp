package com.example.wordpracticeapp.domain.auth

sealed class SignUpResult {
    data class LoggedIn(val user: AuthUser) : SignUpResult()

    data object EmailConfirmationRequired : SignUpResult()
}