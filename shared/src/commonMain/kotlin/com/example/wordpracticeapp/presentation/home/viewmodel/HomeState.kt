package com.example.wordpracticeapp.presentation.home.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
data class HomeState(
    val status: HomeStatus = HomeStatus.Loading,
) : Reducer.State