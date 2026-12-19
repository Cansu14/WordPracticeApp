package com.example.wordpracticeapp.presentation.profile.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.words.WordsLoadError

@Immutable
sealed interface ProfileStatus {
    data object Loading : ProfileStatus

    data class Ready(val content: ProfileReadyContent) : ProfileStatus

    data class Error(val error: WordsLoadError) : ProfileStatus
}

@Immutable
data class ProfileReadyContent(
    val displayName: String,
    val email: String,
    val totalWordCount: Int,
    val practiceCorrectCount: Int,
    val practiceWrongCount: Int,
    val notificationsEnabled: Boolean,
    val logOutConfirmVisible: Boolean = false,
    val logOutInFlight: Boolean = false,
    val editNameVisible: Boolean = false,
    val editNameDraft: String = "",
    val editNameSaving: Boolean = false,
    val editNameError: ProfileEditNameError? = null,
)

enum class ProfileEditNameError {
    Empty,
    SaveFailed,
}