package com.example.wordpracticeapp.data.cache

import com.example.wordpracticeapp.data.home.RECENTLY_ADDED_WORDS_LIMIT
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.domain.home.UserWordCard
import com.example.wordpracticeapp.domain.home.WordOfTheDay
import com.example.wordpracticeapp.domain.profile.ProfileSummary
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.LibraryWord
import com.example.wordpracticeapp.domain.words.WordsLibrary
import kotlinx.serialization.Serializable

@Serializable
internal data class CachedHomeSummary(
    val practiceDate: String,
    val dailyPracticeCount: Int,
    val wordOfTheDay: CachedWordOfTheDay,
    val wotdInMyWords: Boolean,
    val recentlyAddedWords: List<CachedUserWordCard>,
)

@Serializable
internal data class CachedWordOfTheDay(
    val poolWordId: String,
    val term: String,
    val translation: String,
)

@Serializable
internal data class CachedUserWordCard(
    val id: String,
    val term: String,
    val translation: String,
    val categoryId: String? = null,
    val categoryName: String? = null,
    val note: String? = null,
    val masteryScore: Double = 0.0,
    val sourcePoolWordId: String? = null,
)

@Serializable
internal data class CachedWordsLibrary(
    val words: List<CachedLibraryWord>,
    val categories: List<CachedLibraryCategory>,
)

@Serializable
internal data class CachedLibraryWord(
    val id: String,
    val term: String,
    val translation: String,
    val categoryId: String? = null,
    val categoryName: String? = null,
    val note: String? = null,
    val masteryScore: Double = 0.0,
)

@Serializable
internal data class CachedLibraryCategory(
    val id: String,
    val name: String,
)

@Serializable
internal data class CachedProfileSummary(
    val displayName: String,
    val email: String,
    val totalWordCount: Int,
    val practiceCorrectCount: Int,
    val practiceWrongCount: Int,
)

internal fun HomeSummary.toCachePayload() = CachedHomeSummary(
    practiceDate = practiceDate,
    dailyPracticeCount = dailyPracticeCount,
    wordOfTheDay = CachedWordOfTheDay(
        poolWordId = wordOfTheDay.poolWordId,
        term = wordOfTheDay.term,
        translation = wordOfTheDay.translation,
    ),
    wotdInMyWords = wotdInMyWords,
    recentlyAddedWords = recentlyAddedWords.map { word ->
        CachedUserWordCard(
            id = word.id,
            term = word.term,
            translation = word.translation,
            categoryId = word.categoryId,
            categoryName = word.categoryName,
            note = word.note,
            masteryScore = word.masteryScore,
            sourcePoolWordId = word.sourcePoolWordId,
        )
    },
)

internal fun CachedHomeSummary.toDomain() = HomeSummary(
    practiceDate = practiceDate,
    dailyPracticeCount = dailyPracticeCount,
    wordOfTheDay = WordOfTheDay(
        poolWordId = wordOfTheDay.poolWordId,
        term = wordOfTheDay.term,
        translation = wordOfTheDay.translation,
    ),
    wotdInMyWords = wotdInMyWords,
    recentlyAddedWords = recentlyAddedWords
        .take(RECENTLY_ADDED_WORDS_LIMIT)
        .map { word ->
            UserWordCard(
                id = word.id,
                term = word.term,
                translation = word.translation,
                categoryId = word.categoryId,
                categoryName = word.categoryName,
                note = word.note,
                masteryScore = word.masteryScore,
                sourcePoolWordId = word.sourcePoolWordId,
            )
        },
)

internal fun WordsLibrary.toCachePayload() = CachedWordsLibrary(
    words = words.map { word ->
        CachedLibraryWord(
            id = word.id,
            term = word.term,
            translation = word.translation,
            categoryId = word.categoryId,
            categoryName = word.categoryName,
            note = word.note,
            masteryScore = word.masteryScore,
        )
    },
    categories = categories.map { category ->
        CachedLibraryCategory(id = category.id, name = category.name)
    },
)

internal fun CachedWordsLibrary.toDomain() = WordsLibrary(
    words = words.map { word ->
        LibraryWord(
            id = word.id,
            term = word.term,
            translation = word.translation,
            categoryId = word.categoryId,
            categoryName = word.categoryName,
            note = word.note,
            masteryScore = word.masteryScore,
        )
    },
    categories = categories.map { category ->
        LibraryCategory(id = category.id, name = category.name)
    },
)

internal fun List<LibraryCategory>.toCachePayload(): List<CachedLibraryCategory> =
    map { CachedLibraryCategory(id = it.id, name = it.name) }

internal fun List<CachedLibraryCategory>.toDomainCategories(): List<LibraryCategory> =
    map { LibraryCategory(id = it.id, name = it.name) }

internal fun ProfileSummary.toCachePayload() = CachedProfileSummary(
    displayName = displayName,
    email = email,
    totalWordCount = totalWordCount,
    practiceCorrectCount = practiceCorrectCount,
    practiceWrongCount = practiceWrongCount,
)

internal fun CachedProfileSummary.toDomain() = ProfileSummary(
    displayName = displayName,
    email = email,
    totalWordCount = totalWordCount,
    practiceCorrectCount = practiceCorrectCount,
    practiceWrongCount = practiceWrongCount,
)