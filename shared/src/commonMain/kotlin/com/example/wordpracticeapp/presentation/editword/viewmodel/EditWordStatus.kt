package com.example.wordpracticeapp.presentation.editword.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.setcategory.SetCategoryLoadError

@Immutable
data class EditWordStatus(
    val selectedCategoryId: String?,
    val noteInput: String,
    val saving: Boolean = false,
    val categoriesState: EditWordCategoriesState = EditWordCategoriesState.Loading,
    val saveError: EditWordSaveError? = null,
)

@Immutable
sealed interface EditWordCategoriesState {
    data object Loading : EditWordCategoriesState

    data class Ready(
        val categories: List<EditWordCategoryChip>,
    ) : EditWordCategoriesState

    data class Error(
        val error: SetCategoryLoadError,
    ) : EditWordCategoriesState
}

@Immutable
data class EditWordCategoryChip(
    val id: String,
    val name: String,
)
