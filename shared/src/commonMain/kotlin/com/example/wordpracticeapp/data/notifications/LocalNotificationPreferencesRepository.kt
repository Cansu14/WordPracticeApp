package com.example.wordpracticeapp.data.notifications

import com.example.wordpracticeapp.data.local.SecureStringStore
import com.example.wordpracticeapp.domain.notifications.NotificationPreferencesRepository

private const val NOTIFICATIONS_ENABLED_KEY = "notifications_enabled"
private const val DEFAULT_ENABLED = true

internal class LocalNotificationPreferencesRepository(
    private val store: SecureStringStore,
) : NotificationPreferencesRepository {
    override suspend fun areEnabled(): Boolean {
        val raw = store.get(NOTIFICATIONS_ENABLED_KEY) ?: return DEFAULT_ENABLED
        return raw.toBooleanStrictOrNull() ?: DEFAULT_ENABLED
    }

    override suspend fun setEnabled(enabled: Boolean) {
        store.put(NOTIFICATIONS_ENABLED_KEY, enabled.toString())
    }
}
