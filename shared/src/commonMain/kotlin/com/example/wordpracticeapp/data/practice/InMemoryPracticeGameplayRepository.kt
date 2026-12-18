package com.example.wordpracticeapp.data.practice

import com.example.wordpracticeapp.domain.practice.PracticeDeck
import com.example.wordpracticeapp.domain.practice.PracticeGameplayRepository
import com.example.wordpracticeapp.domain.practice.PracticeSessionResult

internal class InMemoryPracticeGameplayRepository : PracticeGameplayRepository {
    private var pendingDeck: PracticeDeck? = null
    private var pendingResult: PracticeSessionResult? = null

    override suspend fun getPendingDeck(): PracticeDeck? = pendingDeck

    override suspend fun savePendingDeck(deck: PracticeDeck) {
        pendingDeck = deck
    }

    override suspend fun clearPendingDeck() {
        pendingDeck = null
    }

    override suspend fun getPendingResult(): PracticeSessionResult? = pendingResult

    override suspend fun savePendingResult(result: PracticeSessionResult) {
        pendingResult = result
    }

    override suspend fun clearPendingResult() {
        pendingResult = null
    }
}
