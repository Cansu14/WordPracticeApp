package com.example.wordpracticeapp.presentation.addcategory.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
data class AddCategoryState(
    val status: AddCategoryStatus = AddCategoryStatus.Loading,
) : Reducer.State