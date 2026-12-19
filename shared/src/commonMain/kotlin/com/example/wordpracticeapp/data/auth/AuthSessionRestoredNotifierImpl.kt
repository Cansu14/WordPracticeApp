package com.example.wordpracticeapp.data.auth

import com.example.wordpracticeapp.domain.auth.AuthSessionRestoredNotifier
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class AuthSessionRestoredNotifierImpl : AuthSessionRestoredNotifier {
    private val events = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    override fun notifySessionRestored() {
        events.tryEmit(Unit)
    }

    override fun observe(): Flow<Unit> = events.asSharedFlow()
}
