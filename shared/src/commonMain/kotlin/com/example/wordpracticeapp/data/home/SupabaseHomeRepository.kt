package com.example.wordpracticeapp.data.home

import com.example.wordpracticeapp.data.demo.DemoPreviewPreferences
import com.example.wordpracticeapp.data.demo.ensureDemoUserWordsPreview
import com.example.wordpracticeapp.data.words.UserWordIdRow
import com.example.wordpracticeapp.domain.home.HomeRepository
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.domain.home.WordOfTheDay
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.rpc
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

internal class SupabaseHomeRepository(
    private val client: SupabaseClient,
    private val demoPreviewPreferences: DemoPreviewPreferences,
) : HomeRepository {
    private val demoPreviewMutex = Mutex()
    private var demoPreviewSeededInProcess = false
    override suspend fun getHomeSummary(forceRefresh: Boolean): HomeSummary {
        val dto = client.postgrest.rpc("get_home_summary").decodeAs<HomeSummaryDto>()
        return dto.toDomain()
    }

    override suspend fun ensureDemoPreviewData() {
        val userId = client.auth.currentUserOrNull()?.id ?: return
        demoPreviewMutex.withLock {
            if (demoPreviewSeededInProcess || demoPreviewPreferences.hasSeeded(userId)) {
                demoPreviewSeededInProcess = true
                return
            }
        }
        client.ensureDemoUserWordsPreview()
        demoPreviewPreferences.markSeeded(userId)
        demoPreviewMutex.withLock { demoPreviewSeededInProcess = true }
    }

    override suspend fun getWordOfTheDay(practiceDate: String): WordOfTheDay {
        val dto = client.postgrest.rpc(
            GET_WORD_OF_THE_DAY_RPC,
            mapOf("p_practice_date" to practiceDate),
        ).decodeAs<WordOfTheDayRpcDto>()
        return WordOfTheDay(
            poolWordId = dto.poolWordId,
            term = dto.term,
            translation = dto.translation,
        )
    }

    override suspend fun addTodayWotdToMyWords() {
        client.postgrest.rpc("add_today_wotd_to_my_words").decodeAs<UserWordDto>()
    }

    override suspend fun removeTodayWotdFromMyWords() {
        client.postgrest.rpc("remove_today_wotd_from_my_words").decodeAs<Boolean>()
    }

    override suspend fun deleteUserWord(wordId: String) {
        val deleted =
            client.postgrest.from(USER_WORDS_TABLE).delete {
                filter {
                    eq("id", wordId)
                }
                select(Columns.list("id"))
            }.decodeList<UserWordIdRow>()
        if (deleted.isEmpty()) {
            error("user_words delete matched 0 rows for id=$wordId")
        }
    }

    companion object {
        private const val USER_WORDS_TABLE = "user_words"
        private const val GET_WORD_OF_THE_DAY_RPC = "get_word_of_the_day"
    }
}

@Serializable
private data class WordOfTheDayRpcDto(
    @SerialName("practice_date") val practiceDate: String,
    @SerialName("pool_word_id") val poolWordId: String,
    val term: String,
    val translation: String,
)