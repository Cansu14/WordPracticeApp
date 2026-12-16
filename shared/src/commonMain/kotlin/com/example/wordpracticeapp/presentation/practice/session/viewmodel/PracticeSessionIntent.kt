package com.example.wordpracticeapp.presentation.practice.session.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeSessionLaunch

sealed interface PracticeSessionIntent : Reducer.Intent {
    data object Opened : PracticeSessionIntent

    data class LaunchLoadSucceeded(val launch: PracticeSessionLaunch) : PracticeSessionIntent

    data object LaunchLoadFailed : PracticeSessionIntent

    data object BackClicked : PracticeSessionIntent
}