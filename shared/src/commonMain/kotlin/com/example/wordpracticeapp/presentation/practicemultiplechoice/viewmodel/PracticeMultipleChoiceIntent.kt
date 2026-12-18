package com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeDeck
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError

sealed interface PracticeMultipleChoiceIntent : Reducer.Intent {
    data object Opened : PracticeMultipleChoiceIntent

    data class DeckLoadSucceeded(val deck: PracticeDeck) : PracticeMultipleChoiceIntent

    data class DeckLoadFailed(val error: PracticeGameplayError) : PracticeMultipleChoiceIntent

    data class OptionSelected(
        val wordId: String,
        val option: String,
    ) : PracticeMultipleChoiceIntent

    data object ApplyClicked : PracticeMultipleChoiceIntent

    data object NextPageClicked : PracticeMultipleChoiceIntent

    data object FinishClicked : PracticeMultipleChoiceIntent

    data object ResultSaveSucceeded : PracticeMultipleChoiceIntent

    data object BackClicked : PracticeMultipleChoiceIntent
}
