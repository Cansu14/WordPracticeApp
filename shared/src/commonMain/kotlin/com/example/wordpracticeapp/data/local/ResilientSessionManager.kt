package com.example.wordpracticeapp.data.local

import io.github.jan.supabase.auth.SessionManager
import io.github.jan.supabase.auth.exception.NoSessionFoundException
import io.github.jan.supabase.auth.user.UserSession

/**
 * Softens Keychain / EncryptedPrefs flakiness so Auth does not hard-crash the sign-in path,
 * while still verifying that a saved session can be read back.
 */
internal class ResilientSessionManager(
    private val delegate: SessionManager,
) : SessionManager {
    override suspend fun saveSession(session: UserSession) {
        repeat(SAVE_ATTEMPTS) {
            val verified = runCatching {
                delegate.saveSession(session)
                delegate.loadSession().accessToken == session.accessToken
            }.getOrDefault(false)
            if (verified) return
        }
        // Last resort write so in-memory Auth can continue; dual-write Keychain mirror may still hold it.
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

    private companion object {
        const val SAVE_ATTEMPTS = 2
    }
}
