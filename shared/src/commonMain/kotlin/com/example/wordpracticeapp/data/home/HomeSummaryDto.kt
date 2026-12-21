package com.example.wordpracticeapp.data.home

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class HomeSummaryDto(
    @SerialName("practice_date") val practiceDate: String,
    @SerialName("daily_practice_count") val dailyPracticeCount: Long,
    @SerialName("word_of_the_day") val wordOfTheDay: WordOfTheDayDto,
    @SerialName("wotd_in_my_words") val wotdInMyWords: Boolean,
    @SerialName("recently_added_words") val recentlyAddedWords: List<UserWordDto> = emptyList(),
)

@Serializable
internal data class WordOfTheDayDto(
    @SerialName("practice_date") val practiceDate: String,
    @SerialName("pool_word_id") val poolWordId: String,
    val term: String,
    val translation: String,
)

@Serializable
internal data class UserWordDto(
    val id: String,
    @SerialName("user_id") val userId: String? = null,
    val term: String,
    val translation: String,
    @SerialName("category_id") val categoryId: String? = null,
    @SerialName("category_name") val categoryName: String? = null,
    val note: String? = null,
    @SerialName("mastery_score") val masteryScore: Double = 0.0,
    @SerialName("source_pool_word_id") val sourcePoolWordId: String? = null,
    @SerialName("created_at") val createdAt: String? = null,
)

internal fun HomeSummaryDto.toDomain() = com.example.wordpracticeapp.domain.home.HomeSummary(
    practiceDate = practiceDate,
    dailyPracticeCount = dailyPracticeCount.coerceIn(0, Int.MAX_VALUE.toLong()).toInt(),
    wordOfTheDay = com.example.wordpracticeapp.domain.home.WordOfTheDay(
        poolWordId = wordOfTheDay.poolWordId,
        term = wordOfTheDay.term,
        translation = wordOfTheDay.translation,
    ),
    wotdInMyWords = wotdInMyWords,
    recentlyAddedWords = recentlyAddedWords
        .take(RECENTLY_ADDED_WORDS_LIMIT)
        .map { word ->
            com.example.wordpracticeapp.domain.home.UserWordCard(
                id = word.id,
                term = word.term,
                translation = word.translation,
                categoryId = word.categoryId,
                categoryName = word.categoryName,
                note = word.note?.takeIf { it.isNotBlank() },
                masteryScore = word.masteryScore.coerceIn(0.0, 100.0),
                sourcePoolWordId = word.sourcePoolWordId,
            )
        },
)

internal const val RECENTLY_ADDED_WORDS_LIMIT = 5
