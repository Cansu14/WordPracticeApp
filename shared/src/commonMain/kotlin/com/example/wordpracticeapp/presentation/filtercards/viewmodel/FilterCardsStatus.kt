package com.example.wordpracticeapp.presentation.filtercards.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig

@Immutable
sealed interface FilterCardsStatus {
    data object Loading : FilterCardsStatus

    data class Ready(val content: FilterCardsReadyContent) : FilterCardsStatus

    data class Error(val error: FilterCardsError) : FilterCardsStatus
}

@Immutable
data class FilterCardsReadyContent(
    val sessionConfig: PracticeSessionConfig,
    val actionError: FilterCardsError? = null,
)