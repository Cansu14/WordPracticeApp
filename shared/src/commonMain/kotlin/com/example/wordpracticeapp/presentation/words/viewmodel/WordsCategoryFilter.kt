package com.example.wordpracticeapp.presentation.words.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.words.LibraryWord

/** Sentinel id for the synthetic “All” filter chip (not a server category). */
const val WORDS_FILTER_ALL_ID = "__all__"

@Immutable
sealed interface WordsCategoryFilter {
    data object All : WordsCategoryFilter

    data class Categories(val ids: Set<String>) : WordsCategoryFilter
}

internal fun filterLibraryWords(
    words: List<WordsListWord>,
    searchQuery: String,
    categoryFilter: WordsCategoryFilter,
): List<WordsListWord> {
    val query = searchQuery.trim()
    return words.filter { word ->
        val matchesSearch = query.isEmpty() ||
            word.term.contains(query, ignoreCase = true) ||
            word.translation.contains(query, ignoreCase = true)
        val matchesCategory = when (categoryFilter) {
            WordsCategoryFilter.All -> true
            is WordsCategoryFilter.Categories -> word.categoryId != null && word.categoryId in categoryFilter.ids
        }
        matchesSearch && matchesCategory
    }
}

@Immutable
data class WordsListWord(
    val id: String,
    val term: String,
    val translation: String,
    val categoryId: String?,
    val categoryName: String?,
)

internal fun LibraryWord.toListWord() = WordsListWord(
    id = id,
    term = term,
    translation = translation,
    categoryId = categoryId,
    categoryName = categoryName,
)