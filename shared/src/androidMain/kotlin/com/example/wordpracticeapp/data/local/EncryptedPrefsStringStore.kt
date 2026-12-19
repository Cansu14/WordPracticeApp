package com.example.wordpracticeapp.data.local

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

internal class EncryptedPrefsStringStore(
    context: Context,
) : SecureStringStore {
    private val appContext = context.applicationContext
    private val prefs: SharedPreferences = createPrefs(appContext)

    override fun get(key: String): String? =
        runCatching { prefs.getString(key, null) }.getOrNull()
            ?: runCatching { fallbackPrefs(appContext).getString(key, null) }.getOrNull()

    override fun put(key: String, value: String) {
        val wrote = runCatching {
            prefs.edit().putString(key, value).apply()
        }.isSuccess
        if (!wrote) {
            fallbackPrefs(appContext).edit().putString(key, value).apply()
        }
    }

    override fun remove(key: String) {
        runCatching { prefs.edit().remove(key).apply() }
        runCatching { fallbackPrefs(appContext).edit().remove(key).apply() }
    }

    private fun createPrefs(context: Context): SharedPreferences =
        runCatching {
            val masterKey = MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()
            EncryptedSharedPreferences.create(
                context,
                PREFS_NAME,
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM,
            )
        }.getOrElse {
            fallbackPrefs(context)
        }

    private fun fallbackPrefs(context: Context): SharedPreferences =
        context.getSharedPreferences(FALLBACK_PREFS_NAME, Context.MODE_PRIVATE)

    private companion object {
        const val PREFS_NAME = "wordpractice_secure_prefs"
        const val FALLBACK_PREFS_NAME = "wordpractice_secure_prefs_fallback"
    }
}
