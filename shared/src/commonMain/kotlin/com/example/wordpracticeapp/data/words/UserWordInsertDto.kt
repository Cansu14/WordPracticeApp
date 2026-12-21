package com.example.wordpracticeapp.data.words

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class UserWordInsertDto(
    @SerialName("user_id") val userId: String,
    val term: String,
    val translation: String,
    @SerialName("category_id") val categoryId: String? = null,
    @SerialName("source_pool_word_id") val sourcePoolWordId: String? = null,
    val note: String? = null,
)