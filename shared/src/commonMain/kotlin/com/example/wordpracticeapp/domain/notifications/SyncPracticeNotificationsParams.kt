package com.example.wordpracticeapp.domain.notifications

data class SyncPracticeNotificationsParams(
    val enabled: Boolean,
    val dailyPracticeCount: Int,
    val dailyGoal: Int,
    val copy: PracticeNotificationCopy,
)
