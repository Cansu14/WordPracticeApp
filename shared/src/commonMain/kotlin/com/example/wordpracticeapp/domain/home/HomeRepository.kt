package com.example.wordpracticeapp.domain.home

interface HomeRepository {
    suspend fun getHomeSummary(): HomeSummary

    suspend fun addTodayWotdToMyWords()

    suspend fun removeTodayWotdFromMyWords()

    suspend fun deleteUserWord(wordId: String)
}