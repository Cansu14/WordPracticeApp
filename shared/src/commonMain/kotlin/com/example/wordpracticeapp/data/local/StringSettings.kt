package com.example.wordpracticeapp.data.local

import com.russhwolf.settings.Settings
import io.github.jan.supabase.auth.SettingsSessionManager

internal class StringSettings(
    private val store: SecureStringStore,
) : Settings {
    override val keys: Set<String>
        get() = emptySet()

    override val size: Int
        get() = if (store.get(SettingsSessionManager.SETTINGS_KEY) != null) 1 else 0

    override fun clear() {
        store.remove(SettingsSessionManager.SETTINGS_KEY)
    }

    override fun remove(key: String) {
        store.remove(key)
    }

    override fun hasKey(key: String): Boolean = store.get(key) != null

    override fun putString(key: String, value: String) {
        store.put(key, value)
    }

    override fun getString(key: String, defaultValue: String): String =
        store.get(key) ?: defaultValue

    override fun getStringOrNull(key: String): String? = store.get(key)

    override fun putInt(key: String, value: Int) = putString(key, value.toString())

    override fun getInt(key: String, defaultValue: Int): Int = getIntOrNull(key) ?: defaultValue

    override fun getIntOrNull(key: String): Int? = getStringOrNull(key)?.toIntOrNull()

    override fun putLong(key: String, value: Long) = putString(key, value.toString())

    override fun getLong(key: String, defaultValue: Long): Long = getLongOrNull(key) ?: defaultValue

    override fun getLongOrNull(key: String): Long? = getStringOrNull(key)?.toLongOrNull()

    override fun putFloat(key: String, value: Float) = putString(key, value.toString())

    override fun getFloat(key: String, defaultValue: Float): Float = getFloatOrNull(key) ?: defaultValue

    override fun getFloatOrNull(key: String): Float? = getStringOrNull(key)?.toFloatOrNull()

    override fun putDouble(key: String, value: Double) = putString(key, value.toString())

    override fun getDouble(key: String, defaultValue: Double): Double = getDoubleOrNull(key) ?: defaultValue

    override fun getDoubleOrNull(key: String): Double? = getStringOrNull(key)?.toDoubleOrNull()

    override fun putBoolean(key: String, value: Boolean) = putString(key, value.toString())

    override fun getBoolean(key: String, defaultValue: Boolean): Boolean = getBooleanOrNull(key) ?: defaultValue

    override fun getBooleanOrNull(key: String): Boolean? = getStringOrNull(key)?.toBooleanStrictOrNull()
}