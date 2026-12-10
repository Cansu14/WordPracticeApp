package com.example.wordpracticeapp.domain.library

import kotlinx.coroutines.flow.Flow

/** Signals that user word library changed on the server (delete, WOTD, category, …). */
interface UserWordsChangeNotifier {
    fun notifyUserWordsChanged()

    fun observe(): Flow<Unit>
}