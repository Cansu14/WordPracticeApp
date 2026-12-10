package com.example.wordpracticeapp.presentation.home.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.home.HomeLoadError
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab

@Immutable
sealed class HomeIntent : Reducer.Intent {
    data object Opened : HomeIntent()

    data object RetryClicked : HomeIntent()

    data class LoadSucceeded(val summary: HomeSummary) : HomeIntent()

    data class LoadFailed(val error: HomeLoadError) : HomeIntent()

    data object WotdActionClicked : HomeIntent()

    data object WotdActionFinished : HomeIntent()

    data class DeleteWordClicked(val wordId: String) : HomeIntent()

    data class DeleteWordSucceeded(val wordId: String) : HomeIntent()

    data class DeleteWordFailed(val wordId: String) : HomeIntent()

    data class BottomTabSelected(val tab: WordPracticeMainTab) : HomeIntent()

    data object PracticeSummaryClicked : HomeIntent()

    data class WordCardClicked(val wordId: String) : HomeIntent()

    data object SetCategoryDismissed : HomeIntent()

    data class SetCategorySaved(
        val wordId: String,
        val categoryId: String?,
        val categoryName: String?,
    ) : HomeIntent()
}