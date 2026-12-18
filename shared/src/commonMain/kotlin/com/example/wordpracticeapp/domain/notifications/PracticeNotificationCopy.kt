package com.example.wordpracticeapp.domain.notifications

data class PracticeNotificationCopy(
    val wotdTitle: String,
    val wotdBody: String,
    val practiceTitle: String,
    val practiceBody: String,
    val practiceProgressFormat: String,
)
