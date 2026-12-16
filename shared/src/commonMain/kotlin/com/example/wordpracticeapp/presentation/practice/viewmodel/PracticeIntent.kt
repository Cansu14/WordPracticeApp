package com.example.wordpracticeapp.presentation.practice.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig
import com.example.wordpracticeapp.domain.practice.PracticeSessionLaunch
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.WordsLoadError

sealed interface PracticeIntent : Reducer.Intent {
    data object Opened : PracticeIntent

    data object ScreenResumed : PracticeIntent

    data class LoadSucceeded(val categories: List<LibraryCategory>) : PracticeIntent

    data class LoadFailed(val error: WordsLoadError) : PracticeIntent

    data class CategoryChipClicked(val categoryId: String) : PracticeIntent

    data object FilterCardsClicked : PracticeIntent

    data object StartPracticeClicked : PracticeIntent

    data class StartPracticePersistSucceeded(val launch: PracticeSessionLaunch) : PracticeIntent

    data object StartPracticePersistFailed : PracticeIntent

    data class SessionConfigLoaded(val config: PracticeSessionConfig) : PracticeIntent
}