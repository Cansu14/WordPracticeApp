package com.example.wordpracticeapp.presentation.words.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.words.WordsLibrary
import com.example.wordpracticeapp.domain.words.WordsLoadError

@Immutable
sealed class WordsIntent : Reducer.Intent {
    data object Opened : WordsIntent()

    data object ScreenResumed : WordsIntent()

    data class LoadSucceeded(val library: WordsLibrary) : WordsIntent()

    data class LoadFailed(val error: WordsLoadError) : WordsIntent()

    data class SearchQueryChanged(val query: String) : WordsIntent()

    data class CategoryChipClicked(val categoryId: String) : WordsIntent()

    data class DeleteWordClicked(val wordId: String) : WordsIntent()

    data class DeleteWordFailed(val wordId: String) : WordsIntent()

    data object ActionErrorDismissed : WordsIntent()

    data object AddWordClicked : WordsIntent()

    data object EditCategoriesClicked : WordsIntent()

    data class WordCardClicked(val wordId: String) : WordsIntent()

    data object SetCategoryDismissed : WordsIntent()

    data class BottomTabSelected(val tab: com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab) : WordsIntent()
}