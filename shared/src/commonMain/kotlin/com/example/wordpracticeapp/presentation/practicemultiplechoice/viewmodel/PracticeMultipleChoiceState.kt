package com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeAnswerOutcome
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError

@Immutable
data class PracticeMultipleChoiceState(
    val status: PracticeMultipleChoiceStatus = PracticeMultipleChoiceStatus.Loading,
) : Reducer.State

@Immutable
sealed interface PracticeMultipleChoiceStatus {
    data object Loading : PracticeMultipleChoiceStatus

    data class Ready(val content: PracticeMultipleChoiceReadyContent) : PracticeMultipleChoiceStatus

    data class Error(val error: PracticeGameplayError) : PracticeMultipleChoiceStatus
}

@Immutable
data class PracticeMultipleChoiceReadyContent(
    val languageDirection: PracticeLanguageDirection,
    val questions: List<PracticeMultipleChoiceQuestion>,
    val pageIndex: Int = 0,
    val pageApplied: Boolean = false,
)

@Immutable
data class PracticeMultipleChoiceQuestion(
    val wordId: String,
    val promptText: String,
    val answerText: String,
    val options: List<String>,
    val selectedOption: String? = null,
    val outcome: PracticeAnswerOutcome? = null,
)
