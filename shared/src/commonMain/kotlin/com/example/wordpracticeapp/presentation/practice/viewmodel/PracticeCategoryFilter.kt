package com.example.wordpracticeapp.presentation.practice.viewmodel

import androidx.compose.runtime.Immutable

const val PRACTICE_FILTER_ALL_ID = "__all__"

@Immutable
sealed interface PracticeCategoryFilter {
    data object All : PracticeCategoryFilter

    data class Categories(val ids: Set<String>) : PracticeCategoryFilter
}

@Immutable
data class PracticeCategoryOption(
    val id: String,
    val name: String,
)