package com.example.wordpracticeapp.data.home

import com.example.wordpracticeapp.domain.home.HomeRepository
import com.example.wordpracticeapp.domain.home.HomeSummary
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.rpc
import io.ktor.client.network.sockets.SocketTimeoutException

class SupabaseHomeRepository(
    private val client: SupabaseClient,
) : HomeRepository {
    override suspend fun getHomeSummary(): HomeSummary {
        val dto = client.postgrest.rpc("get_home_summary").decodeAs<HomeSummaryDto>()
        return dto.toDomain()
    }

    override suspend fun addTodayWotdToMyWords() {
        client.postgrest.rpc("add_today_wotd_to_my_words").decodeAs<UserWordDto>()
    }

    override suspend fun removeTodayWotdFromMyWords() {
        client.postgrest.rpc("remove_today_wotd_from_my_words").decodeAs<Boolean>()
    }

    override suspend fun deleteUserWord(wordId: String) {
        client.postgrest.from(USER_WORDS_TABLE).delete {
            filter {
                eq("id", wordId)
            }
        }
    }

    companion object {
        private const val USER_WORDS_TABLE = "user_words"
    }
}

internal fun Throwable.isLikelyNetworkError(): Boolean = when (this) {
    is SocketTimeoutException -> true
    else -> message?.contains("network", ignoreCase = true) == true ||
        message?.contains("connection", ignoreCase = true) == true
}