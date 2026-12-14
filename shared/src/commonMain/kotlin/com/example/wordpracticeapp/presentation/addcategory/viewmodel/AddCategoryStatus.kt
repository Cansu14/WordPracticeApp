package com.example.wordpracticeapp.presentation.addcategory.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError

@Immutable
sealed interface AddCategoryStatus {
    data object Loading : AddCategoryStatus

    @Immutable
    data class Form(
        val nameInput: String,
        val saving: Boolean,
        val saveError: CreateCategoryError?,
    ) : AddCategoryStatus
}