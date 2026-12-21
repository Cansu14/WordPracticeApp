package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.words.WordsLoadError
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
    val addCategorySheetOpen: Boolean = false,
    val editCategoryVisible: Boolean = false,
    val editCategoryId: String? = null,
    val editCategoryDraft: String = "",
    val editCategorySaving: Boolean = false,
    val editCategoryError: EditCategoryNameError? = null,
    val actionError: WordActionError? = null,
)

@Immutable
data class EditCategoryRow(
    val id: String,
    val name: String,
    val wordCount: Int,
)

enum class EditCategoryNameError {
    Empty,
    Duplicate,
    SaveFailed,
}
