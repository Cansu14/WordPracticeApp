package com.example.wordpracticeapp.presentation.setcategory.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.setcategory.SetCategoryLoadError

@Immutable
sealed class SetCategoryIntent : Reducer.Intent {
    data class Opened(
        val categoryId: String?,
        val categoryName: String?,
    ) : SetCategoryIntent()

    data class CategoryToggled(val categoryId: String) : SetCategoryIntent()

    data object SaveClicked : SetCategoryIntent()

    data object CancelClicked : SetCategoryIntent()

    data class LoadSucceeded(
        val categories: List<SetCategoryChipModel>,
        val selectedCategoryId: String?,
    ) : SetCategoryIntent()

    data class LoadFailed(val error: SetCategoryLoadError) : SetCategoryIntent()

    data object SaveSucceeded : SetCategoryIntent()

    data class SaveFailed(val error: SetCategoryLoadError) : SetCategoryIntent()
}