package com.example.wordpracticeapp.data.profile

import com.example.wordpracticeapp.domain.profile.ProfileRepository
import com.example.wordpracticeapp.domain.profile.ProfileSummary
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns

private const val PROFILES_TABLE = "profiles"
private const val USER_WORDS_TABLE = "user_words"

class SupabaseProfileRepository(
    private val client: SupabaseClient,
) : ProfileRepository {
    override suspend fun getProfileSummary(): ProfileSummary {
        val sessionUser = client.auth.currentUserOrNull()
            ?: error("No active session")
        val email = sessionUser.email.orEmpty()
        val profile = runCatching {
            client.postgrest.from(PROFILES_TABLE)
                .select(Columns.list("display_name")) {
                    filter {
                        eq("id", sessionUser.id)
                    }
                }
                .decodeSingle<ProfileRowDto>()
        }.getOrNull()
        val displayName = profile?.displayName?.trim().orEmpty().ifEmpty {
            email.substringBefore('@')
        }
        val wordIds = client.postgrest.from(USER_WORDS_TABLE)
            .select(Columns.list("id")) {
                filter {}
            }
            .decodeList<UserWordIdRowDto>()
        return ProfileSummary(
            displayName = displayName,
            email = email,
            totalWordCount = wordIds.size,
            // TODO(profile-practice-results): load from practice attempt stats when Practice ships.
            practiceCorrectCount = 0,
            practiceWrongCount = 0,
        )
    }
}