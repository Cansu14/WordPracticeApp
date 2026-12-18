package com.example.wordpracticeapp.data.practice

import com.example.wordpracticeapp.domain.practice.PracticeAnswerTotals
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeHistoryRepository
import com.example.wordpracticeapp.domain.practice.PracticeSessionResult
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

internal class SupabasePracticeHistoryRepository(
    private val client: SupabaseClient,
) : PracticeHistoryRepository {
    override suspend fun completeSession(result: PracticeSessionResult) {
        val userId = client.auth.currentUserOrNull()?.id
            ?: error("No active session")
        val params = result.toDailyCompletionParams()
        client.postgrest.from(PRACTICE_SESSIONS_TABLE).insert(
            PracticeSessionInsertDto(
                userId = userId,
                challengeMode = params.challengeMode,
                correctCount = params.correctCount,
                wrongCount = params.wrongCount,
                notAnsweredCount = params.notAnsweredCount,
                cardsPracticed = params.cardsPracticed,
                countsForDaily = true,
            ),
        )
    }

    override suspend fun recordGradedAnswers(correctCount: Int, wrongCount: Int) {
        val userId = client.auth.currentUserOrNull()?.id
            ?: error("No active session")
        client.postgrest.from(PRACTICE_SESSIONS_TABLE).insert(
            PracticeSessionInsertDto(
                userId = userId,
                challengeMode = null,
                correctCount = correctCount.coerceAtLeast(0),
                wrongCount = wrongCount.coerceAtLeast(0),
                notAnsweredCount = 0,
                cardsPracticed = 0,
                countsForDaily = false,
            ),
        )
    }

    override suspend fun practiceAnswerTotals(): PracticeAnswerTotals {
        val rows = runCatching {
            client.postgrest.from(PRACTICE_SESSIONS_TABLE)
                .select(Columns.list("correct_count", "wrong_count")) {
                    filter {}
                }
                .decodeList<PracticeStatRowDto>()
        }.getOrDefault(emptyList())
        return PracticeAnswerTotals(
            correctCount = rows.sumOf { it.correctCount.coerceAtLeast(0) },
            wrongCount = rows.sumOf { it.wrongCount.coerceAtLeast(0) },
        )
    }

    private companion object {
        const val PRACTICE_SESSIONS_TABLE = "practice_sessions"
    }
}

@Serializable
private data class PracticeSessionInsertDto(
    @SerialName("user_id") val userId: String,
    @SerialName("challenge_mode") val challengeMode: String? = null,
    @SerialName("correct_count") val correctCount: Int,
    @SerialName("wrong_count") val wrongCount: Int,
    @SerialName("not_answered_count") val notAnsweredCount: Int,
    @SerialName("cards_practiced") val cardsPracticed: Int,
    @SerialName("counts_for_daily") val countsForDaily: Boolean,
)

@Serializable
private data class PracticeStatRowDto(
    @SerialName("correct_count") val correctCount: Int = 0,
    @SerialName("wrong_count") val wrongCount: Int = 0,
)

private data class PracticeSessionDailyParams(
    val challengeMode: String,
    val correctCount: Int,
    val wrongCount: Int,
    val notAnsweredCount: Int,
    val cardsPracticed: Int,
)

/**
 * Finish only bumps today's practice. Correct/wrong were already written on each Check
 * via [PracticeHistoryRepository.recordGradedAnswers], so scored completions store zeros
 * here to avoid double-counting Profile totals.
 */
private fun PracticeSessionResult.toDailyCompletionParams(): PracticeSessionDailyParams = when (this) {
    is PracticeSessionResult.Scored -> PracticeSessionDailyParams(
        challengeMode = challengeMode.toDbValue(),
        correctCount = 0,
        wrongCount = 0,
        notAnsweredCount = notAnsweredCount,
        cardsPracticed = 0,
    )

    is PracticeSessionResult.CardOnlySummary -> PracticeSessionDailyParams(
        challengeMode = challengeMode.toDbValue(),
        correctCount = 0,
        wrongCount = 0,
        notAnsweredCount = 0,
        cardsPracticed = cardsPracticed,
    )
}

private fun PracticeChallengeMode.toDbValue(): String = when (this) {
    PracticeChallengeMode.MultipleChoice -> "multiple_choice"
    PracticeChallengeMode.Writing -> "writing"
    PracticeChallengeMode.CardOnly -> "card_only"
}
