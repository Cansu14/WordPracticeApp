package com.example.wordpracticeapp.presentation.practice.session.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode

sealed interface PracticeSessionIntent : Reducer.Intent {
    data object Opened : PracticeSessionIntent

    data class LoadingModeResolved(
        val challengeMode: PracticeChallengeMode,
    ) : PracticeSessionIntent

    data class DeckReady(val challengeMode: PracticeChallengeMode) : PracticeSessionIntent

    data object DeckEmpty : PracticeSessionIntent

    data object LaunchLoadFailed : PracticeSessionIntent

    data object BackClicked : PracticeSessionIntent
}
