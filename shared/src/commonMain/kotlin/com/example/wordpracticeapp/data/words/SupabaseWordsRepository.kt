package com.example.wordpracticeapp.data.words

import com.example.wordpracticeapp.domain.addword.CreatedUserWord
import com.example.wordpracticeapp.domain.addword.WordTranslationResolveResult
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.LibraryWord
import com.example.wordpracticeapp.domain.words.WordsLibrary
import com.example.wordpracticeapp.domain.words.WordsRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.functions.functions
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import io.github.jan.supabase.postgrest.rpc
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import kotlinx.serialization.json.Json

class SupabaseWordsRepository(
    private val client: SupabaseClient,
) : WordsRepository {
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    override suspend fun listLibraryCategories(forceRefresh: Boolean): List<LibraryCategory> =
        client.postgrest
            .from(USER_CATEGORIES_TABLE)
            .select {
                filter {}
                order("name", Order.ASCENDING)
            }
            .decodeList<LibraryCategoryDto>()
            .map { LibraryCategory(id = it.id, name = it.name) }

    override suspend fun getWordsLibrary(forceRefresh: Boolean): WordsLibrary {
        val categories = listLibraryCategories()
        val categoryNameById = categories.associate { it.id to it.name }
        val words = client.postgrest
            .from(USER_WORDS_TABLE)
            .select {
                filter {}
                order("created_at", Order.DESCENDING)
            }
            .decodeList<UserWordLibraryRowDto>()
            .map { row ->
                LibraryWord(
                    id = row.id,
                    term = row.term,
                    translation = row.translation,
                    categoryId = row.categoryId,
                    categoryName = row.categoryId?.let { categoryNameById[it] },
                    note = row.note?.takeIf { it.isNotBlank() },
                    masteryScore = row.masteryScore.coerceIn(0.0, 100.0),
                )
            }
        return WordsLibrary(words = words, categories = categories)
    }

    override suspend fun resolveWordTranslation(term: String, persist: Boolean): WordTranslationResolveResult {
        val trimmed = term.trim()
        if (trimmed.isEmpty()) return WordTranslationResolveResult.Missing

        lookupPoolWord(trimmed)?.let { return it }

        invokeResolveEdgeFunction(term = trimmed, persist = persist)?.let { return it }

        return WordTranslationResolveResult.Missing
    }

    override suspend fun createUserWord(
        term: String,
        translation: String?,
        categoryId: String?,
        sourcePoolWordId: String?,
        note: String?,
    ): CreatedUserWord {
        val userId = client.auth.currentUserOrNull()?.id ?: error("Not authenticated")
        val inserted = client.postgrest.from(USER_WORDS_TABLE).insert(
            UserWordInsertDto(
                userId = userId,
                term = term.trim(),
                translation = translation?.trim().orEmpty(),
                categoryId = categoryId,
                sourcePoolWordId = sourcePoolWordId,
                note = note?.trim()?.takeIf { it.isNotEmpty() },
            ),
        ) {
            select(Columns.list("id", "term", "translation", "category_id"))
        }.decodeSingle<UserWordLibraryRowDto>()
        return CreatedUserWord(
            id = inserted.id,
            term = inserted.term,
            translation = inserted.translation,
            categoryId = inserted.categoryId,
            sourcePoolWordId = sourcePoolWordId,
        )
    }

    private suspend fun invokeResolveEdgeFunction(
        term: String,
        persist: Boolean,
    ): WordTranslationResolveResult? {
        return runCatching {
            val httpResponse = client.functions.invoke(
                function = RESOLVE_TRANSLATION_FUNCTION,
                body = ResolveWordTranslationRequest(term = term, persist = persist),
            )
            if (!httpResponse.status.isSuccess()) return@runCatching null
            val bodyText = httpResponse.bodyAsText()
            val response = json.decodeFromString<ResolveWordTranslationResponse>(bodyText)
            if (response.error != null) return@runCatching null
            when (response.status) {
                "resolved" -> {
                    val translation = response.translation?.trim().orEmpty()
                    if (translation.isEmpty()) return@runCatching null
                    val poolId = response.poolWordId?.trim()?.takeIf { it.isNotEmpty() }
                    if (persist && poolId == null) return@runCatching null
                    WordTranslationResolveResult.Resolved(
                        translation = translation,
                        poolWordId = poolId,
                    )
                }
                else -> null
            }
        }.getOrNull()
    }

    private suspend fun lookupPoolWord(term: String): WordTranslationResolveResult? {
        val rows = runCatching {
            client.postgrest
                .rpc(FIND_POOL_WORD_RPC, mapOf("p_term" to term))
                .decodeList<PoolWordLookupRowDto>()
        }.getOrElse {
            client.postgrest
                .from(POOL_WORDS_TABLE)
                .select(Columns.list("id", "term", "translation"))
                .decodeList<PoolWordLookupRowDto>()
                .filter { row -> row.term.trim().equals(term, ignoreCase = true) }
        }
        val row = rows.firstOrNull() ?: return null
        return WordTranslationResolveResult.Resolved(
            translation = row.translation,
            poolWordId = row.id,
        )
    }

    companion object {
        private const val USER_WORDS_TABLE = "user_words"
        private const val USER_CATEGORIES_TABLE = "user_categories"
        private const val POOL_WORDS_TABLE = "pool_words"
        private const val RESOLVE_TRANSLATION_FUNCTION = "resolve-word-translation"
        private const val FIND_POOL_WORD_RPC = "find_pool_word_by_term"
    }
}