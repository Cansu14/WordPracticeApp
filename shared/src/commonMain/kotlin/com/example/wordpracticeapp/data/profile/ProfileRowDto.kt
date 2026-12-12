package com.example.wordpracticeapp.data.profile

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class ProfileRowDto(
    @SerialName("display_name") val displayName: String? = null,
)

@Serializable
internal data class UserWordIdRowDto(
    val id: String,
)