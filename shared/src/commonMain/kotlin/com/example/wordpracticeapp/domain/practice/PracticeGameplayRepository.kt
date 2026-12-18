package com.example.wordpracticeapp.domain.practice

interface PracticeGameplayRepository {
    suspend fun getPendingDeck(): PracticeDeck?

    suspend fun savePendingDeck(deck: PracticeDeck)

    suspend fun clearPendingDeck()

    suspend fun getPendingResult(): PracticeSessionResult?

    suspend fun savePendingResult(result: PracticeSessionResult)

    suspend fun clearPendingResult()
}
