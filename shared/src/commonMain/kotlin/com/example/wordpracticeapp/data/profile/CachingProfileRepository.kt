package com.example.wordpracticeapp.data.profile

import com.example.wordpracticeapp.data.cache.ScreenDataCacheStore
import com.example.wordpracticeapp.domain.profile.ProfileRepository
import com.example.wordpracticeapp.domain.profile.ProfileSummary

internal class CachingProfileRepository(
    private val delegate: SupabaseProfileRepository,
    private val cache: ScreenDataCacheStore,
) : ProfileRepository {
    override suspend fun getProfileSummary(forceRefresh: Boolean): ProfileSummary {
        if (!forceRefresh) {
            cache.readProfileSummary()?.let { return it }
        }
        val remote = delegate.getProfileSummary()
        cache.writeProfileSummary(remote)
        return remote
    }

    override suspend fun updateDisplayName(displayName: String) {
        delegate.updateDisplayName(displayName)
        cache.readProfileSummary()?.let { cached ->
            cache.writeProfileSummary(cached.copy(displayName = displayName))
        }
    }
}