package com.example.wordpracticeapp.data.setcategory

import com.example.wordpracticeapp.data.words.UserWordIdRow
import com.example.wordpracticeapp.domain.setcategory.SetCategoryRepository
import com.example.wordpracticeapp.domain.setcategory.UserCategory
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order

class SupabaseSetCategoryRepository(
    private val client: SupabaseClient,
) : SetCategoryRepository {
    override suspend fun listCategories(): List<UserCategory> =
        client.postgrest
            .from(USER_CATEGORIES_TABLE)
            .select {
                filter {}
                order("name", Order.ASCENDING)
            }
            .decodeList<UserCategoryDto>()
            .map { it.toDomain() }

    override suspend fun updateWordCategory(
        wordId: String,
        categoryId: String?,
    ) {
        val updated =
            client.postgrest.from(USER_WORDS_TABLE).update(
                update = {
                    if (categoryId == null) {
                        setToNull("category_id")
                    } else {
                        set("category_id", categoryId)
                    }
                },
                request = {
                    filter {
                        eq("id", wordId)
                    }
                    select(Columns.list("id"))
                },
            ).decodeList<UserWordIdRow>()
        if (updated.isEmpty()) {
            error("user_words update matched 0 rows for id=$wordId")
        }
    }

    companion object {
        private const val USER_CATEGORIES_TABLE = "user_categories"
        private const val USER_WORDS_TABLE = "user_words"
    }
}