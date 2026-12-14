package com.example.wordpracticeapp.presentation.practice.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.words.WordsLoadError

@Immutable
sealed interface PracticeStatus {
    data object Loading : PracticeStatus

    data class Ready(val content: PracticeReadyContent) : PracticeStatus

    data class Error(val error: WordsLoadError) : PracticeStatus
}

@Immutable
data class PracticeReadyContent(
    val categories: List<PracticeCategoryOption>,
    val categoryFilter: PracticeCategoryFilter,
)