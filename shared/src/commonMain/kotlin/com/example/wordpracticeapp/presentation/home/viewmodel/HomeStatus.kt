package com.example.wordpracticeapp.presentation.home.viewmodel

import androidx.compose.runtime.Immutable

@Immutable
sealed interface HomeStatus {
    data object Loading : HomeStatus

    data object Ready : HomeStatus
}