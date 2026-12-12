package com.example.wordpracticeapp.domain.addword

data class CreatedUserWord(
    val id: String,
    val term: String,
    val translation: String,
    val categoryId: String?,
    val sourcePoolWordId: String?,
)