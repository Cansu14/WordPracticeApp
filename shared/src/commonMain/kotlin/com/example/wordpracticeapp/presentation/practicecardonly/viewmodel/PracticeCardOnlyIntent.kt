package com.example.wordpracticeapp.presentation.practicecardonly.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeDeck
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError

sealed interface PracticeCardOnlyIntent : Reducer.Intent {
    data object Opened : PracticeCardOnlyIntent

    data class DeckLoadSucceeded(val deck: PracticeDeck) : PracticeCardOnlyIntent

    data class DeckLoadFailed(val error: PracticeGameplayError) : PracticeCardOnlyIntent

    data class CardRevealClicked(val wordId: String) : PracticeCardOnlyIntent

    data object NextPageClicked : PracticeCardOnlyIntent

    data object FinishClicked : PracticeCardOnlyIntent

    data object ResultSaveSucceeded : PracticeCardOnlyIntent

    data object BackClicked : PracticeCardOnlyIntent
}
