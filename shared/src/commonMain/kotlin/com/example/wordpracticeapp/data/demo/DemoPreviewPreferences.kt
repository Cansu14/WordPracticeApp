package com.example.wordpracticeapp.data.demo

import com.example.wordpracticeapp.data.local.SecureStringStore

/** Persists demo seed per user so cold start does not re-run `ensure_demo_user_words`. */
internal class DemoPreviewPreferences(
    private val store: SecureStringStore,
) {
    fun hasSeeded(userId: String): Boolean =
        store.get(key(userId)) == VALUE_SEEDED

    fun markSeeded(userId: String) {
        store.put(key(userId), VALUE_SEEDED)
    }

    private fun key(userId: String): String = "$KEY_PREFIX$userId"

    private companion object {
        /** Bump when starter seed RPC changes so existing installs re-run once. */
        const val KEY_PREFIX = "demo_preview_seeded_v3:"
        const val VALUE_SEEDED = "1"
    }
}