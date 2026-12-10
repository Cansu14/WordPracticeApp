package com.example.wordpracticeapp.presentation.setcategory.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
sealed class SetCategoryEffect : Reducer.Effect {
    data object Dismiss : SetCategoryEffect()

    data class Saved(
        val wordId: String,
        val categoryId: String?,
        val categoryName: String?,
    ) : SetCategoryEffect()
}