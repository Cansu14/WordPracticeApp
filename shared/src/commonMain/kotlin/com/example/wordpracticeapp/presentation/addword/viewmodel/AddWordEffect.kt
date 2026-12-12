package com.example.wordpracticeapp.presentation.addword.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

sealed interface AddWordEffect : Reducer.Effect {
    data object NavigateBack : AddWordEffect
}