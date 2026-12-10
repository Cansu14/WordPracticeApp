package com.example.wordpracticeapp.presentation.setcategory.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
data class SetCategoryState(
    val wordId: String,
    val term: String,
    val translation: String,
    val status: SetCategoryStatus = SetCategoryStatus(
        selectedCategoryId = null,
        saving = false,
        categoriesState = SetCategoryCategoriesState.Loading,
    ),
) : Reducer.State