package com.example.wordpracticeapp.presentation.editword.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
sealed class EditWordEffect : Reducer.Effect {
    data object Dismiss : EditWordEffect()

    data class Saved(
        val wordId: String,
        val categoryId: String?,
        val categoryName: String?,
        val note: String?,
    ) : EditWordEffect()
}
