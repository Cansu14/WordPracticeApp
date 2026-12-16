package com.example.wordpracticeapp.presentation.practice.session.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeSessionLaunch

@Immutable
data class PracticeSessionState(
    val status: PracticeSessionStatus = PracticeSessionStatus.Loading,
) : Reducer.State

@Immutable
sealed interface PracticeSessionStatus {
    data object Loading : PracticeSessionStatus

    data class Ready(val launch: PracticeSessionLaunch) : PracticeSessionStatus

    data object LaunchLoadFailed : PracticeSessionStatus
}