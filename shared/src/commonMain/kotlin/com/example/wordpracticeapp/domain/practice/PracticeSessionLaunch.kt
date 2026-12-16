package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter

data class PracticeSessionLaunch(
    val sessionConfig: PracticeSessionConfig,
    val categoryFilter: LibraryCategoryFilter,
    val categoryCatalog: List<LibraryCategory> = emptyList(),
)