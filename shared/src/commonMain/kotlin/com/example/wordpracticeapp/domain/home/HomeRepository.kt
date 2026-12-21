package com.example.wordpracticeapp.domain.home

interface HomeRepository {
    suspend fun getHomeSummary(forceRefresh: Boolean = false): HomeSummary

    /** Demo seed only — not part of routine refresh (avoids re-adding removed words). */
    suspend fun ensureDemoPreviewData()

    /** Ensures and returns WOTD for a UTC practice date (`YYYY-MM-DD`). */
    suspend fun getWordOfTheDay(practiceDate: String): WordOfTheDay

    suspend fun addTodayWotdToMyWords()

    suspend fun removeTodayWotdFromMyWords()

    suspend fun deleteUserWord(wordId: String)
}