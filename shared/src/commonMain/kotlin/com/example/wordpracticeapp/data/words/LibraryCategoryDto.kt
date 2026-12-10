package com.example.wordpracticeapp.data.words

import kotlinx.serialization.Serializable

@Serializable
internal data class LibraryCategoryDto(
    val id: String,
    val name: String,
)