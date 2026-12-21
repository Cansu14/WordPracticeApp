package com.example.wordpracticeapp.domain.home

data class HomeSummary(
    val practiceDate: String,
    val dailyPracticeCount: Int,
    val wordOfTheDay: WordOfTheDay,
    val wotdInMyWords: Boolean,
    val recentlyAddedWords: List<UserWordCard>,
)

data class WordOfTheDay(
    val poolWordId: String,
    val term: String,
    val translation: String,
)

data class UserWordCard(
    val id: String,
    val term: String,
    val translation: String,
    val categoryId: String? = null,
    val categoryName: String?,
    val note: String? = null,
    val masteryScore: Double = 0.0,
    val sourcePoolWordId: String? = null,
)