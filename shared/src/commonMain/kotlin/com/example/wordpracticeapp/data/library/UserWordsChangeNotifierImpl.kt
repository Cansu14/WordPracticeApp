package com.example.wordpracticeapp.data.library

import com.example.wordpracticeapp.domain.library.UserWordsChangeNotifier
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class UserWordsChangeNotifierImpl : UserWordsChangeNotifier {
    private val events = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    override fun notifyUserWordsChanged() {
        events.tryEmit(Unit)
    }

    override fun observe(): Flow<Unit> = events.asSharedFlow()
}