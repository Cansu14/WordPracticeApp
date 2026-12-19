package com.example.wordpracticeapp.data.profile

import com.example.wordpracticeapp.domain.practice.PracticeAnswerTotals
import com.example.wordpracticeapp.domain.practice.PracticeHistoryRepository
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
    private val practiceHistoryRepository: PracticeHistoryRepository,
) : ProfileRepository {
    override suspend fun getProfileSummary(forceRefresh: Boolean): ProfileSummary {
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
        val practiceTotals = runCatching {
            practiceHistoryRepository.practiceAnswerTotals()
        }.getOrDefault(PracticeAnswerTotals(correctCount = 0, wrongCount = 0))
        return ProfileSummary(
            displayName = displayName,
            email = email,
            totalWordCount = wordIds.size,
            practiceCorrectCount = practiceTotals.correctCount,
            practiceWrongCount = practiceTotals.wrongCount,
        )
    }

    override suspend fun updateDisplayName(displayName: String) {
        val sessionUser = client.auth.currentUserOrNull()
            ?: error("No active session")
        val updated = client.postgrest.from(PROFILES_TABLE).update(
            update = {
                set("display_name", displayName)
            },
            request = {
                filter {
                    eq("id", sessionUser.id)
                }
                select(Columns.list("id"))
            },
        ).decodeList<UserWordIdRowDto>()
        if (updated.isEmpty()) {
            error("profiles update matched 0 rows for id=${sessionUser.id}")
        }
    }
}
