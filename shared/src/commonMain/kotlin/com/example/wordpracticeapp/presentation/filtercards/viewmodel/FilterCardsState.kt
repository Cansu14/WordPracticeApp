package com.example.wordpracticeapp.presentation.filtercards.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
@Immutable
data class FilterCardsState(
    val status: FilterCardsStatus = FilterCardsStatus.Loading,
) : Reducer.State