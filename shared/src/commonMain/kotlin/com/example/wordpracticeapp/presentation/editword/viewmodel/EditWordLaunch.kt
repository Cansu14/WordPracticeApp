package com.example.wordpracticeapp.presentation.editword.viewmodel

import androidx.compose.runtime.Immutable

@Immutable
data class EditWordLaunch(
    val wordId: String,
    val term: String,
    val translation: String,
    val categoryId: String?,
    val categoryName: String? = null,
    val note: String? = null,
)
