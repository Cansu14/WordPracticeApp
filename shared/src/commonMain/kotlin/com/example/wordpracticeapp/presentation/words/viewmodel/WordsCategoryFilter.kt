package com.example.wordpracticeapp.presentation.words.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import com.example.wordpracticeapp.domain.words.LibraryWord
import com.example.wordpracticeapp.domain.words.matchesWordCategory

internal fun filterLibraryWords(
    words: List<WordsListWord>,
    searchQuery: String,
    categoryFilter: LibraryCategoryFilter,
): List<WordsListWord> {
    val query = searchQuery.trim()
    return words.filter { word ->
        val matchesSearch = query.isEmpty() ||
            word.term.contains(query, ignoreCase = true) ||
            word.translation.contains(query, ignoreCase = true)
        val matchesCategory = categoryFilter.matchesWordCategory(word.categoryId)
        matchesSearch && matchesCategory
    }.sortedWith(
        compareBy<WordsListWord, String>(String.CASE_INSENSITIVE_ORDER) { it.term.trim() }
            .thenBy { it.id },
    )
}

@Immutable
data class WordsListWord(
    val id: String,
    val term: String,
    val translation: String,
    val categoryId: String?,
    val categoryName: String?,
    val note: String? = null,
    val masteryScore: Double = 0.0,
)

internal fun LibraryWord.toListWord() = WordsListWord(
    id = id,
    term = term,
    translation = translation,
    categoryId = categoryId,
    categoryName = categoryName,
    note = note,
    masteryScore = masteryScore,
)