package com.example.wordpracticeapp.domain.auth

import kotlinx.coroutines.flow.Flow

/** Fired when Auth imports a session from an email-confirm / OAuth deep link. */
interface AuthSessionRestoredNotifier {
    fun notifySessionRestored()

    fun observe(): Flow<Unit>
}
