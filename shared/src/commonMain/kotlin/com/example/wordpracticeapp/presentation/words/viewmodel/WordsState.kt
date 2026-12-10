package com.example.wordpracticeapp.presentation.words.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
data class WordsState(
    val status: WordsStatus = WordsStatus.Loading,
) : Reducer.State