package com.example.wordpracticeapp.presentation.filtercards.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeCardCount
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig

sealed interface FilterCardsIntent : Reducer.Intent {
    data object Opened : FilterCardsIntent

    data class SessionConfigLoadSucceeded(val config: PracticeSessionConfig) : FilterCardsIntent

    data object SessionConfigLoadFailed : FilterCardsIntent

    data object BackClicked : FilterCardsIntent

    data class LanguageDirectionSelected(val direction: PracticeLanguageDirection) : FilterCardsIntent

    data class ChallengeModeSelected(val mode: PracticeChallengeMode) : FilterCardsIntent

    data class CardCountSelected(val count: PracticeCardCount) : FilterCardsIntent

    data object ApplyFiltersClicked : FilterCardsIntent

    data object ApplyFiltersSaveSucceeded : FilterCardsIntent

    data object ApplyFiltersSaveFailed : FilterCardsIntent
}