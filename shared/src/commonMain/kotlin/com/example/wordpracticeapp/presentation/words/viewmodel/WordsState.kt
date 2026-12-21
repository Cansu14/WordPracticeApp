package com.example.wordpracticeapp.presentation.words.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter

@Immutable
data class WordsState(
    val status: WordsStatus = WordsStatus.Loading,
    val retainedCategoryFilter: LibraryCategoryFilter = LibraryCategoryFilter.All,
    val retainedSearchQuery: String = "",
) : Reducer.State
