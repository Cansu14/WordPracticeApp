package com.example.wordpracticeapp.presentation.practice.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
data class PracticeState(
    val status: PracticeStatus = PracticeStatus.Loading,
) : Reducer.State