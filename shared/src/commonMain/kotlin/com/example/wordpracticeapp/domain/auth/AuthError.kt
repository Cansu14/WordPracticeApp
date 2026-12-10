package com.example.wordpracticeapp.domain.auth

sealed class AuthError : Exception() {
    override val message: String?
        get() = null

    data class EmailTaken(
        override val cause: Throwable? = null,
    ) : AuthError()

    data class WeakPassword(
        override val cause: Throwable? = null,
    ) : AuthError()

    data class Network(
        override val cause: Throwable? = null,
    ) : AuthError()

    data class InvalidCredentials(
        override val cause: Throwable? = null,
    ) : AuthError()

    data class Unknown(
        override val cause: Throwable? = null,
    ) : AuthError()
}