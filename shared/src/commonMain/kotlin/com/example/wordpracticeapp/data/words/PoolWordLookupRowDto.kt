package com.example.wordpracticeapp.data.words

import kotlinx.serialization.Serializable

@Serializable
internal data class PoolWordLookupRowDto(
    val id: String,
    val term: String,
    val translation: String,
)