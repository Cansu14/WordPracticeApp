package com.example.wordpracticeapp.domain.practice

interface PracticeSetupRepository {
    suspend fun getSessionConfig(): PracticeSessionConfig

    suspend fun saveSessionConfig(config: PracticeSessionConfig)

    suspend fun getPendingSessionLaunch(): PracticeSessionLaunch?

    suspend fun savePendingSessionLaunch(launch: PracticeSessionLaunch)

    suspend fun clearPendingSessionLaunch()
}