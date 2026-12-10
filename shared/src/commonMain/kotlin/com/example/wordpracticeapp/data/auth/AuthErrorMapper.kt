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
    generateSequence(this) { it.cause }.forEach { throwable ->
        when (throwable) {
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

    AuthErrorCode.InvalidCredentials -> AuthError.InvalidCredentials(cause = cause)

    AuthErrorCode.OverEmailSendRateLimit,
    AuthErrorCode.OverRequestRateLimit,
    AuthErrorCode.OverSmsSendRateLimit,
    AuthErrorCode.RequestTimeout,
    AuthErrorCode.HookTimeout,
    AuthErrorCode.HookTimeoutAfterRetry,
    -> AuthError.Network(cause = cause)

    null -> AuthError.Unknown(cause = cause)

    else -> AuthError.Unknown(cause = cause)
}