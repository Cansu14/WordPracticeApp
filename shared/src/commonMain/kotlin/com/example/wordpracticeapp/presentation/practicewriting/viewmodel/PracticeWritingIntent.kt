package com.example.wordpracticeapp.presentation.practicewriting.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeDeck
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError

sealed interface PracticeWritingIntent : Reducer.Intent {
    data object Opened : PracticeWritingIntent

    data class DeckLoadSucceeded(val deck: PracticeDeck) : PracticeWritingIntent

    data class DeckLoadFailed(val error: PracticeGameplayError) : PracticeWritingIntent

    data class AnswerChanged(val value: String) : PracticeWritingIntent

    data object HintClicked : PracticeWritingIntent

    data object CheckClicked : PracticeWritingIntent

    data object NextClicked : PracticeWritingIntent

    data object FinishClicked : PracticeWritingIntent

    data object ResultSaveSucceeded : PracticeWritingIntent

    data object BackClicked : PracticeWritingIntent
}
