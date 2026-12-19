package com.example.wordpracticeapp.data.auth

import com.example.wordpracticeapp.domain.auth.AuthRepository
import com.example.wordpracticeapp.domain.auth.AuthUser
import com.example.wordpracticeapp.domain.auth.SignUpResult
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class SupabaseAuthRepository(
    private val client: SupabaseClient,
) : AuthRepository {
    override suspend fun hasActiveSession(): Boolean =
        client.auth.currentSessionOrNull() != null

    override suspend fun signOut() {
        client.auth.signOut()
    }

    override suspend fun signUp(
        email: String,
        password: String,
        uiLanguageCode: String,
    ): SignUpResult {
        try {
            client.auth.signUpWith(
                provider = Email,
                redirectUrl = AuthDeepLink.REDIRECT_URL,
            ) {
                this.email = email
                this.password = password
                data = buildJsonObject {
                    put("ui_language", uiLanguageCode)
                }
            }
            client.auth.awaitInitialization()
            return currentUser()?.let { SignUpResult.LoggedIn(it) }
                ?: SignUpResult.EmailConfirmationRequired
        } catch (throwable: Throwable) {
            throw throwable.toAuthError()
        }
    }

    override suspend fun signIn(email: String, password: String): AuthUser {
        try {
            client.auth.signInWith(Email) {
                this.email = email
                this.password = password
            }
            client.auth.awaitInitialization()
            currentUser()?.let { return it }
            val session = client.auth.currentSessionOrNull()
                ?: error("Sign-in succeeded but no user session was present")
            val user = session.user
                ?: client.auth.retrieveUserForCurrentSession(updateSession = true)
            return AuthUser(id = user.id, email = user.email)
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
