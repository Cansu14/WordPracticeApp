package com.example.wordpracticeapp.presentation.practice.session.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode

@Immutable
data class PracticeSessionState(
    val status: PracticeSessionStatus = PracticeSessionStatus.Loading(),
) : Reducer.State

@Immutable
sealed interface PracticeSessionStatus {
    data class Loading(
        val challengeMode: PracticeChallengeMode? = null,
    ) : PracticeSessionStatus

    data object EmptyDeck : PracticeSessionStatus

    data object LaunchLoadFailed : PracticeSessionStatus
}
