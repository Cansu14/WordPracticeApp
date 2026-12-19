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

    /** Auth / email send rate limit (often misread as offline). */
    data class RateLimited(
        override val cause: Throwable? = null,
    ) : AuthError()

    data class InvalidCredentials(
        override val cause: Throwable? = null,
    ) : AuthError()

    /** Password sign-in while email confirm is still pending. */
    data class EmailNotConfirmed(
        override val cause: Throwable? = null,
    ) : AuthError()

    data class Unknown(
        override val cause: Throwable? = null,
    ) : AuthError()
}