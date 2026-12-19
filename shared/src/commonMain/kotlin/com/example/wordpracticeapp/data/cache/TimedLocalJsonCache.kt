package com.example.wordpracticeapp.data.cache

import com.example.wordpracticeapp.data.local.SecureStringStore
import kotlin.time.Clock
import kotlin.time.Instant
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
internal data class TimedCacheEnvelope(
    val savedAtEpochMillis: Long,
    val payload: String,
)

internal class TimedLocalJsonCache(
    private val store: SecureStringStore,
) {
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    internal inline fun <reified T> readFresh(key: String, ttlMillis: Long): T? {
        val raw = store.get(key) ?: return null
        val envelope = runCatching { json.decodeFromString<TimedCacheEnvelope>(raw) }.getOrNull()
            ?: run {
                store.remove(key)
                return null
            }
        val age = Clock.System.now() - Instant.fromEpochMilliseconds(envelope.savedAtEpochMillis)
        if (age.inWholeMilliseconds > ttlMillis) {
            store.remove(key)
            return null
        }
        return runCatching { json.decodeFromString<T>(envelope.payload) }.getOrNull()
            ?: run {
                store.remove(key)
                null
            }
    }

    internal inline fun <reified T> write(key: String, value: T) {
        val envelope = TimedCacheEnvelope(
            savedAtEpochMillis = Clock.System.now().toEpochMilliseconds(),
            payload = json.encodeToString(value),
        )
        store.put(key, json.encodeToString(envelope))
    }

    internal fun remove(key: String) {
        store.remove(key)
    }

    internal fun removeAll(keys: Iterable<String>) {
        keys.forEach(::remove)
    }
}