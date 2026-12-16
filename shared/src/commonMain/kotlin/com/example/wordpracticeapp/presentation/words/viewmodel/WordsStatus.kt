package com.example.wordpracticeapp.presentation.words.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryLaunch

@Immutable
sealed interface WordsStatus {
    data object Loading : WordsStatus

    data class Ready(val content: WordsReadyContent) : WordsStatus

    data class Error(val error: WordsLoadError) : WordsStatus
}

@Immutable
data class WordsReadyContent(
    val allWords: List<WordsListWord>,
    val categories: List<WordsCategoryOption>,
    val searchQuery: String,
    val categoryFilter: LibraryCategoryFilter,
    val visibleWords: List<WordsListWord>,
    val deletingWordIds: Set<String> = emptySet(),
    val setCategoryLaunch: SetCategoryLaunch? = null,
    val actionError: WordActionError? = null,
) {
    val overlayBlocksWordActions: Boolean
        get() = setCategoryLaunch != null
}

@Immutable
data class WordsCategoryOption(
    val id: String,
    val name: String,
)