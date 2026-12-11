package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
data class EditCategoriesState(
    val status: EditCategoriesStatus = EditCategoriesStatus.Loading,
) : Reducer.State