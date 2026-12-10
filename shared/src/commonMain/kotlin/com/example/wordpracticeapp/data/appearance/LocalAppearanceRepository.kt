package com.example.wordpracticeapp.data.appearance

import com.example.wordpracticeapp.data.local.SecureStringStore
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.appearance.AppearanceRepository

internal class LocalAppearanceRepository(
    private val store: SecureStringStore,
) : AppearanceRepository {
    override suspend fun get(): AppearanceMode? =
        AppearanceMode.fromKey(store.get(APPEARANCE_KEY))

    override suspend fun save(mode: AppearanceMode) {
        store.put(APPEARANCE_KEY, mode.key)
    }
}