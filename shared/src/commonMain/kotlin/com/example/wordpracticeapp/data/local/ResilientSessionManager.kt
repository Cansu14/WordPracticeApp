package com.example.wordpracticeapp.data.local

import io.github.jan.supabase.auth.SessionManager
import io.github.jan.supabase.auth.exception.NoSessionFoundException
import io.github.jan.supabase.auth.user.UserSession

/**
 * Session persistence must not fail the Auth flow. Keychain / EncryptedPrefs
 * write errors otherwise surface as a generic "Could not sign in".
 */
internal class ResilientSessionManager(
    private val delegate: SessionManager,
) : SessionManager {
    override suspend fun saveSession(session: UserSession) {
        runCatching { delegate.saveSession(session) }
    }

    override suspend fun loadSession(): UserSession =
        try {
            delegate.loadSession()
        } catch (_: NoSessionFoundException) {
            throw NoSessionFoundException()
        } catch (_: Throwable) {
            throw NoSessionFoundException()
        }

    override suspend fun deleteSession() {
        runCatching { delegate.deleteSession() }
    }
}
