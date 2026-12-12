package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.addcategory.AddCategorySheetState
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError

sealed interface EditCategoriesStatus {
    data object Loading : EditCategoriesStatus

    data class Ready(val content: EditCategoriesReadyContent) : EditCategoriesStatus

    data class Error(val error: WordsLoadError) : EditCategoriesStatus
}

@Immutable
data class EditCategoriesReadyContent(
    val categories: List<EditCategoryRow>,
    val deletingCategoryIds: Set<String> = emptySet(),
    val addCategorySheet: AddCategorySheetState = AddCategorySheetState.Hidden,
    val actionError: WordActionError? = null,
)

@Immutable
data class EditCategoryRow(
    val id: String,
    val name: String,
    val wordCount: Int,
)