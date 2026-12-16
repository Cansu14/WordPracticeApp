package com.example.wordpracticeapp.presentation.filtercards.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

sealed interface FilterCardsEffect : Reducer.Effect {
    data object NavigateBack : FilterCardsEffect
}