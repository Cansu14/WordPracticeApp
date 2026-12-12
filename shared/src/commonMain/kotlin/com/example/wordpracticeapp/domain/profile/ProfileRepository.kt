package com.example.wordpracticeapp.domain.profile

interface ProfileRepository {
    suspend fun getProfileSummary(): ProfileSummary
}