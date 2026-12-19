package com.example.wordpracticeapp.data.auth

import com.example.wordpracticeapp.domain.auth.AuthError
import io.github.jan.supabase.auth.exception.AuthErrorCode
import kotlin.test.Test
import kotlin.test.assertTrue

class AuthErrorMapperTest {
    @Test
    fun emailSendRateLimit_mapsToRateLimited_notNetwork() {
        val error = AuthErrorCode.OverEmailSendRateLimit.toDomainAuthError(RuntimeException("rate"))
        assertTrue(error is AuthError.RateLimited)
    }

    @Test
    fun requestRateLimit_mapsToRateLimited() {
        val error = AuthErrorCode.OverRequestRateLimit.toDomainAuthError(RuntimeException("rate"))
        assertTrue(error is AuthError.RateLimited)
    }

    @Test
    fun invalidCredentials_stillMapsCorrectly() {
        val error = AuthErrorCode.InvalidCredentials.toDomainAuthError(RuntimeException("bad"))
        assertTrue(error is AuthError.InvalidCredentials)
    }

    @Test
    fun emailNotConfirmed_mapsToEmailNotConfirmed() {
        val error = AuthErrorCode.EmailNotConfirmed.toDomainAuthError(RuntimeException("confirm"))
        assertTrue(error is AuthError.EmailNotConfirmed)
    }

    @Test
    fun messageFallback_emailNotConfirmed() {
        val error = RuntimeException("AuthApi: email_not_confirmed").toAuthError()
        assertTrue(error is AuthError.EmailNotConfirmed)
    }
}
