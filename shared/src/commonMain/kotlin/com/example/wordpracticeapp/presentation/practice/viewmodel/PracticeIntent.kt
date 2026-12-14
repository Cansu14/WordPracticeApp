package com.example.wordpracticeapp.presentation.practice.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.words.WordsLibrary
import com.example.wordpracticeapp.domain.words.WordsLoadError
sealed interface PracticeIntent : Reducer.Intent {
    data object Opened : PracticeIntent

    data object ScreenResumed : PracticeIntent

    data class LoadSucceeded(val library: WordsLibrary) : PracticeIntent

    data class LoadFailed(val error: WordsLoadError) : PracticeIntent

    data class CategoryChipClicked(val categoryId: String) : PracticeIntent

    data object FilterCardsClicked : PracticeIntent

    data object StartPracticeClicked : PracticeIntent
}