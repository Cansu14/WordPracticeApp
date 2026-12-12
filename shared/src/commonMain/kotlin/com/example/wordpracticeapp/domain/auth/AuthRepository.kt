package com.example.wordpracticeapp.domain.auth

interface AuthRepository {
    suspend fun signIn(email: String, password: String): AuthUser

    suspend fun signUp(
        email: String,
        password: String,
        uiLanguageCode: String,
    ): SignUpResult

    suspend fun hasActiveSession(): Boolean

    suspend fun signOut()
}