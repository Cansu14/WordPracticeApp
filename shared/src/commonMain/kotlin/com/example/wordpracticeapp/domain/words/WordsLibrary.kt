package com.example.wordpracticeapp.domain.words

data class WordsLibrary(
    val words: List<LibraryWord>,
    val categories: List<LibraryCategory>,
)

data class LibraryWord(
    val id: String,
    val term: String,
    val translation: String,
    val categoryId: String?,
    val categoryName: String?,
    val note: String? = null,
    val masteryScore: Double = 0.0,
)

data class LibraryCategory(
    val id: String,
    val name: String,
)