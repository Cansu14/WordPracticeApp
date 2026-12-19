package com.example.wordpracticeapp.data.auth

import com.example.wordpracticeapp.domain.auth.AuthError
import io.github.jan.supabase.auth.exception.AuthErrorCode
import io.github.jan.supabase.auth.exception.AuthRestException
import io.github.jan.supabase.auth.exception.AuthWeakPasswordException
import io.github.jan.supabase.exceptions.HttpRequestException
import io.github.jan.supabase.exceptions.RestException
import io.ktor.client.network.sockets.ConnectTimeoutException
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.plugins.HttpRequestTimeoutException

internal fun Throwable.toAuthError(): AuthError {
    if (this is AuthError) return this
    generateSequence(this) { it.cause }.forEach { throwable ->
        when (throwable) {
            is AuthError -> return throwable
            is AuthWeakPasswordException -> return AuthError.WeakPassword(cause = this)
            is AuthRestException -> return throwable.toAuthError(cause = this)
            is RestException -> return throwable.toAuthError(cause = this)
            is SocketTimeoutException,
            is ConnectTimeoutException,
            is HttpRequestTimeoutException,
            is HttpRequestException,
            -> return AuthError.Network(cause = this)
        }
    }
    val blob = generateSequence(this) { it.cause }
        .mapNotNull { it.message }
        .joinToString(" ")
        .lowercase()
    if (blob.contains("rate_limit") || blob.contains("rate limit")) {
        return AuthError.RateLimited(cause = this)
    }
    if (blob.contains("email_not_confirmed") || blob.contains("email not confirmed")) {
        return AuthError.EmailNotConfirmed(cause = this)
    }
    if (blob.contains("invalid_credentials") || blob.contains("invalid login")) {
        return AuthError.InvalidCredentials(cause = this)
    }
    return AuthError.Unknown(cause = this)
}

private fun AuthRestException.toAuthError(cause: Throwable): AuthError {
    val code = errorCode ?: AuthErrorCode.fromValue(error)
    return code.toDomainAuthError(cause)
}

private fun RestException.toAuthError(cause: Throwable): AuthError {
    val code = AuthErrorCode.fromValue(error)
    return code.toDomainAuthError(cause)
}

internal fun AuthErrorCode?.toDomainAuthError(cause: Throwable): AuthError = when (this) {
    AuthErrorCode.EmailExists,
    AuthErrorCode.UserAlreadyExists,
    -> AuthError.EmailTaken(cause = cause)

    AuthErrorCode.WeakPassword -> AuthError.WeakPassword(cause = cause)

    AuthErrorCode.InvalidCredentials,
    AuthErrorCode.UserNotFound,
    -> AuthError.InvalidCredentials(cause = cause)

    AuthErrorCode.EmailNotConfirmed,
    AuthErrorCode.PhoneNotConfirmed,
    -> AuthError.EmailNotConfirmed(cause = cause)

    AuthErrorCode.OverEmailSendRateLimit,
    AuthErrorCode.OverRequestRateLimit,
    AuthErrorCode.OverSmsSendRateLimit,
    -> AuthError.RateLimited(cause = cause)

    AuthErrorCode.RequestTimeout,
    AuthErrorCode.HookTimeout,
    AuthErrorCode.HookTimeoutAfterRetry,
    -> AuthError.Unknown(cause = cause)

    null -> AuthError.Unknown(cause = cause)

    else -> AuthError.Unknown(cause = cause)
}