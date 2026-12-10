package com.example.wordpracticeapp.data.auth

import com.example.wordpracticeapp.domain.auth.AuthRepository
import com.example.wordpracticeapp.domain.auth.AuthUser
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email

class SupabaseAuthRepository(
    private val client: SupabaseClient,
) : AuthRepository {
    override suspend fun hasActiveSession(): Boolean =
        client.auth.currentSessionOrNull() != null

    override suspend fun signIn(email: String, password: String): AuthUser {
        try {
            client.auth.signInWith(Email) {
                this.email = email
                this.password = password
            }
            return currentUser() ?: error("Sign-in succeeded but no user session was present")
        } catch (throwable: Throwable) {
            throw throwable.toAuthError()
        }
    }

    private fun currentUser(): AuthUser? {
        val session = client.auth.currentSessionOrNull() ?: return null
        val user = session.user ?: return null
        return AuthUser(id = user.id, email = user.email)
    }
}