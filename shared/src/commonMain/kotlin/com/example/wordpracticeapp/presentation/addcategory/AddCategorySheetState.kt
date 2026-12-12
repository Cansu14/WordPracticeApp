package com.example.wordpracticeapp.presentation.addcategory

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError

@Immutable
sealed interface AddCategorySheetState {
    data object Hidden : AddCategorySheetState

    data class Visible(
        val nameInput: String,
        val saving: Boolean = false,
        val saveError: CreateCategoryError? = null,
    ) : AddCategorySheetState
}