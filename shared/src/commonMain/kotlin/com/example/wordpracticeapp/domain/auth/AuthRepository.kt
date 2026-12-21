package com.example.wordpracticeapp.domain.auth

import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun signIn(email: String, password: String): AuthUser

    suspend fun signUp(
        email: String,
        password: String,
        uiLanguageCode: String,
    ): SignUpResult

    suspend fun hasActiveSession(): Boolean

    /**
     * Emits when Auth becomes authenticated after cold-start storage restore
     * (or a later refresh). Used as a Login→Home safety net if bootstrap raced.
     */
    fun observeBecameAuthenticated(): Flow<Unit>

    suspend fun signOut()
}