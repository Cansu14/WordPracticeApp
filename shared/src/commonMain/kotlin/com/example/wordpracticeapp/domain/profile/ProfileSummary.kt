package com.example.wordpracticeapp.domain.profile

data class ProfileSummary(
    val displayName: String,
    val email: String,
    val totalWordCount: Int,
    val practiceCorrectCount: Int,
    val practiceWrongCount: Int,
)