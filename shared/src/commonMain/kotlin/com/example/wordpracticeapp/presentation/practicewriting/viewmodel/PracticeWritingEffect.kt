package com.example.wordpracticeapp.presentation.practicewriting.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

sealed interface PracticeWritingEffect : Reducer.Effect {
    data object NavigateBack : PracticeWritingEffect

    data object NavigateToResult : PracticeWritingEffect
}
