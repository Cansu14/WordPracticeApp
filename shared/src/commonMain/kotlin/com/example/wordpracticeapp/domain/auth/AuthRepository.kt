package com.example.wordpracticeapp.domain.auth

interface AuthRepository {
    suspend fun signIn(email: String, password: String): AuthUser

    suspend fun hasActiveSession(): Boolean
}