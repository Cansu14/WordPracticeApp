package com.example.wordpracticeapp.presentation.setcategory.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.setcategory.SetCategoryLoadError

@Immutable
data class SetCategoryStatus(
    val selectedCategoryId: String?,
    val saving: Boolean,
    val categoriesState: SetCategoryCategoriesState,
    val saveError: SetCategoryLoadError? = null,
)

@Immutable
sealed interface SetCategoryCategoriesState {
    data object Loading : SetCategoryCategoriesState

    data class Ready(
        val categories: List<SetCategoryChipModel>,
    ) : SetCategoryCategoriesState

    data class Error(
        val error: SetCategoryLoadError,
    ) : SetCategoryCategoriesState
}

@Immutable
data class SetCategoryChipModel(
    val id: String,
    val name: String,
)