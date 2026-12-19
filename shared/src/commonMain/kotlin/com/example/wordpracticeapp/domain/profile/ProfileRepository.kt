package com.example.wordpracticeapp.domain.profile

interface ProfileRepository {
    suspend fun getProfileSummary(forceRefresh: Boolean = false): ProfileSummary

    suspend fun updateDisplayName(displayName: String)
}