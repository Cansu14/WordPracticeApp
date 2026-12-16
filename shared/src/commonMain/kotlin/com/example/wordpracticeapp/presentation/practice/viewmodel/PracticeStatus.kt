package com.example.wordpracticeapp.presentation.practice.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import com.example.wordpracticeapp.domain.words.WordsLoadError

@Immutable
sealed interface PracticeStatus {
    data object Loading : PracticeStatus

    data class Ready(val content: PracticeReadyContent) : PracticeStatus

    data class Error(val error: WordsLoadError) : PracticeStatus
}

@Immutable
data class PracticeReadyContent(
    val categories: List<LibraryCategory>,
    val categoryFilter: LibraryCategoryFilter,
    val sessionConfig: PracticeSessionConfig = PracticeSessionConfig.Default,
    val actionError: WordActionError? = null,
)