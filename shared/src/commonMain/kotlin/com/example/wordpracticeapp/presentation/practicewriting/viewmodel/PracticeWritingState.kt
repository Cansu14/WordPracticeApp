package com.example.wordpracticeapp.presentation.practicewriting.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeAnswerOutcome
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError

@Immutable
data class PracticeWritingState(
    val status: PracticeWritingStatus = PracticeWritingStatus.Loading,
) : Reducer.State

@Immutable
sealed interface PracticeWritingStatus {
    data object Loading : PracticeWritingStatus

    data class Ready(val content: PracticeWritingReadyContent) : PracticeWritingStatus

    data class Error(val error: PracticeGameplayError) : PracticeWritingStatus
}

@Immutable
data class PracticeWritingReadyContent(
    val languageDirection: PracticeLanguageDirection,
    val questions: List<PracticeWritingQuestion>,
    val currentIndex: Int = 0,
    val typedAnswer: String = "",
    val hintedLength: Int = 0,
    val userTypedFreely: Boolean = false,
    val usedFullHint: Boolean = false,
    val graded: Boolean = false,
    val outcomes: List<PracticeAnswerOutcome> = emptyList(),
    val answerHistory: List<PracticeWritingAnswerRecord> = emptyList(),
) {
    val currentQuestion: PracticeWritingQuestion
        get() = questions[currentIndex]

    val isLastQuestion: Boolean
        get() = currentIndex >= questions.lastIndex
}

@Immutable
data class PracticeWritingAnswerRecord(
    val typedAnswer: String,
    val outcome: PracticeAnswerOutcome,
    val usedFullHint: Boolean,
)

@Immutable
data class PracticeWritingQuestion(
    val wordId: String,
    val promptText: String,
    val answerText: String,
    val categoryName: String?,
)
