package com.example.wordpracticeapp.data.words

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class ResolveWordTranslationRequest(
    val term: String,
    val persist: Boolean = true,
)

@Serializable
internal data class ResolveWordTranslationResponse(
    val status: String,
    val translation: String? = null,
    @SerialName("pool_word_id") val poolWordId: String? = null,
    val error: String? = null,
)