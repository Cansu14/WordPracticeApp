package com.example.wordpracticeapp.data.words

import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.LibraryWord
import com.example.wordpracticeapp.domain.words.WordsLibrary
import com.example.wordpracticeapp.domain.words.WordsRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Order

class SupabaseWordsRepository(
    private val client: SupabaseClient,
) : WordsRepository {
    override suspend fun getWordsLibrary(): WordsLibrary {
        val categories = client.postgrest
            .from(USER_CATEGORIES_TABLE)
            .select {
                filter {}
                order("name", Order.ASCENDING)
            }
            .decodeList<LibraryCategoryDto>()
            .map { LibraryCategory(id = it.id, name = it.name) }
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
                )
            }
        return WordsLibrary(words = words, categories = categories)
    }

    companion object {
        private const val USER_WORDS_TABLE = "user_words"
        private const val USER_CATEGORIES_TABLE = "user_categories"
    }
}