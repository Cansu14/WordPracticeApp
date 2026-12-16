package com.example.wordpracticeapp.data.practice

import com.example.wordpracticeapp.data.local.SecureStringStore
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig
import com.example.wordpracticeapp.domain.practice.PracticeSessionLaunch
import com.example.wordpracticeapp.domain.practice.PracticeSetupRepository

internal class LocalPracticeSetupRepository(
    private val store: SecureStringStore,
) : PracticeSetupRepository {
    private var pendingSessionLaunch: PracticeSessionLaunch? = null

    override suspend fun getSessionConfig(): PracticeSessionConfig =
        PracticeSessionConfigCodec.decode(store.get(PracticeSessionConfigCodec.storageKey()))
            ?: PracticeSessionConfig.Default

    override suspend fun saveSessionConfig(config: PracticeSessionConfig) {
        store.put(PracticeSessionConfigCodec.storageKey(), PracticeSessionConfigCodec.encode(config))
    }

    override suspend fun getPendingSessionLaunch(): PracticeSessionLaunch? = pendingSessionLaunch

    override suspend fun savePendingSessionLaunch(launch: PracticeSessionLaunch) {
        pendingSessionLaunch = launch
    }

    override suspend fun clearPendingSessionLaunch() {
        pendingSessionLaunch = null
    }
}