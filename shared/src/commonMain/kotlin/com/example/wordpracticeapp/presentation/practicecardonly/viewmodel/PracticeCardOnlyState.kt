package com.example.wordpracticeapp.presentation.practicecardonly.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError

@Immutable
data class PracticeCardOnlyState(
    val status: PracticeCardOnlyStatus = PracticeCardOnlyStatus.Loading,
) : Reducer.State

@Immutable
sealed interface PracticeCardOnlyStatus {
    data object Loading : PracticeCardOnlyStatus

    data class Ready(val content: PracticeCardOnlyReadyContent) : PracticeCardOnlyStatus

    data class Error(val error: PracticeGameplayError) : PracticeCardOnlyStatus
}

@Immutable
data class PracticeCardOnlyReadyContent(
    val languageDirection: PracticeLanguageDirection,
    val cards: List<PracticeCardOnlyCard>,
    val pageIndex: Int = 0,
)

@Immutable
data class PracticeCardOnlyCard(
    val wordId: String,
    val promptText: String,
    val answerText: String,
    val categoryName: String?,
    val revealed: Boolean = false,
)
