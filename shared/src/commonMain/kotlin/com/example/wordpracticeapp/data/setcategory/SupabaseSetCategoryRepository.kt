package com.example.wordpracticeapp.data.setcategory

import com.example.wordpracticeapp.domain.setcategory.SetCategoryRepository
import com.example.wordpracticeapp.domain.setcategory.UserCategory
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

class SupabaseSetCategoryRepository(
    private val client: SupabaseClient,
) : SetCategoryRepository {
    override suspend fun listCategories(): List<UserCategory> =
        client.postgrest
            .from(USER_CATEGORIES_TABLE)
            .select {
                filter {}
                order("name", io.github.jan.supabase.postgrest.query.Order.ASCENDING)
            }
            .decodeList<UserCategoryDto>()
            .map { it.toDomain() }

    override suspend fun updateWordCategory(
        wordId: String,
        categoryId: String?,
    ) {
        client.postgrest.from(USER_WORDS_TABLE).update(
            UserWordCategoryPatch(categoryId = categoryId),
        ) {
            filter {
                eq("id", wordId)
            }
        }
    }

    companion object {
        private const val USER_CATEGORIES_TABLE = "user_categories"
        private const val USER_WORDS_TABLE = "user_words"
    }
}

@Serializable
private data class UserWordCategoryPatch(
    @SerialName("category_id") val categoryId: String? = null,
)