package com.example.wordpracticeapp.presentation.setcategory.viewmodel

import androidx.compose.runtime.Immutable

@Immutable
data class SetCategoryLaunch(
    val wordId: String,
    val term: String,
    val translation: String,
    val categoryId: String?,
    val categoryName: String? = null,
)