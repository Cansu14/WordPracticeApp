package com.example.wordpracticeapp.presentation.practiceresult.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeSessionResult
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError

@Immutable
data class PracticeResultState(
    val status: PracticeResultStatus = PracticeResultStatus.Loading,
) : Reducer.State

@Immutable
sealed interface PracticeResultStatus {
    data object Loading : PracticeResultStatus

    data class Ready(val result: PracticeSessionResult) : PracticeResultStatus

    data class Error(val error: PracticeGameplayError) : PracticeResultStatus
}
