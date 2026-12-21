package com.example.wordpracticeapp.presentation.editword.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
data class EditWordState(
    val wordId: String,
    val term: String,
    val translation: String,
    val status: EditWordStatus,
) : Reducer.State
