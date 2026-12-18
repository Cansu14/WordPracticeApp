package com.example.wordpracticeapp.domain.notifications

interface NotificationPreferencesRepository {
    suspend fun areEnabled(): Boolean
    suspend fun setEnabled(enabled: Boolean)
}
