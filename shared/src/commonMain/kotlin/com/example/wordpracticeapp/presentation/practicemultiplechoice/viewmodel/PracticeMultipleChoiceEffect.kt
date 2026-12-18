package com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

sealed interface PracticeMultipleChoiceEffect : Reducer.Effect {
    data object NavigateBack : PracticeMultipleChoiceEffect

    data object NavigateToResult : PracticeMultipleChoiceEffect
}
