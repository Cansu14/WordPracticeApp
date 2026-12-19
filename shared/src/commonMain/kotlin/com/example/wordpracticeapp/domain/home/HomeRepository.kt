package com.example.wordpracticeapp.domain.home

interface HomeRepository {
    suspend fun getHomeSummary(forceRefresh: Boolean = false): HomeSummary

    /** Demo seed only — not part of routine refresh (avoids re-adding removed words). */
    suspend fun ensureDemoPreviewData()

    suspend fun addTodayWotdToMyWords()

    suspend fun removeTodayWotdFromMyWords()

    suspend fun deleteUserWord(wordId: String)
}