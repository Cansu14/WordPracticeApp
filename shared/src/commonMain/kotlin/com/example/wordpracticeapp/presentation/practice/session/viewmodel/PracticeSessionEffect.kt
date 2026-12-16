package com.example.wordpracticeapp.presentation.practice.session.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

sealed interface PracticeSessionEffect : Reducer.Effect {
    data object NavigateBack : PracticeSessionEffect
}