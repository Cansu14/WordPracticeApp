package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.words.WordsLoadError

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
)

@Immutable
sealed interface AddCategorySheetState {
    data object Hidden : AddCategorySheetState

    data class Visible(
        val nameInput: String,
        val saving: Boolean = false,
        val saveError: CreateCategoryError? = null,
    ) : AddCategorySheetState
}

@Immutable
data class EditCategoryRow(
    val id: String,
    val name: String,
    val wordCount: Int,
)