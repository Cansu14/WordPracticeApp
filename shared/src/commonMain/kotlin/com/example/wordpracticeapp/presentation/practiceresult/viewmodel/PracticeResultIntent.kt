package com.example.wordpracticeapp.presentation.practiceresult.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeSessionResult
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError

sealed interface PracticeResultIntent : Reducer.Intent {
    data object Opened : PracticeResultIntent

    data class ResultLoadSucceeded(val result: PracticeSessionResult) : PracticeResultIntent

    data class ResultLoadFailed(val error: PracticeGameplayError) : PracticeResultIntent

    data object RestartClicked : PracticeResultIntent

    data object DoneClicked : PracticeResultIntent
}
