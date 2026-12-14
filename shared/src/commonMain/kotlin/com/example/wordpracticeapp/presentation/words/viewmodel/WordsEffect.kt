package com.example.wordpracticeapp.presentation.words.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
sealed class WordsEffect : Reducer.Effect {
    data object NavigateToAddWord : WordsEffect()

    data object NavigateToEditCategories : WordsEffect()
}