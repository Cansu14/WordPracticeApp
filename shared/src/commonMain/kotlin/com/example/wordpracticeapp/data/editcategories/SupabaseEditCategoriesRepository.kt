package com.example.wordpracticeapp.data.editcategories

import com.example.wordpracticeapp.data.setcategory.UserCategoryDto
import com.example.wordpracticeapp.domain.editcategories.EditCategoriesRepository
import com.example.wordpracticeapp.domain.editcategories.UserCategoryWithWordCount
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order

class SupabaseEditCategoriesRepository(
    private val client: SupabaseClient,
) : EditCategoriesRepository {
    override suspend fun listCategoriesWithWordCounts(): List<UserCategoryWithWordCount> {
        val categories = client.postgrest
            .from(USER_CATEGORIES_TABLE)
            .select {
                filter {}
                order("name", Order.ASCENDING)
            }
            .decodeList<UserCategoryDto>()
        val wordCategoryIds = client.postgrest
            .from(USER_WORDS_TABLE)
            .select(Columns.list("category_id")) {
                filter {}
            }
            .decodeList<UserWordCategoryIdRow>()
        val countByCategoryId = wordCategoryIds
            .mapNotNull { it.categoryId }
            .groupingBy { it }
            .eachCount()
        return categories.map { category ->
            UserCategoryWithWordCount(
                id = category.id,
                name = category.name,
                wordCount = countByCategoryId[category.id] ?: 0,
            )
        }
    }

    override suspend fun createCategory(name: String): UserCategoryWithWordCount {
        val userId = client.auth.currentUserOrNull()?.id ?: error("Not authenticated")
        val inserted = client.postgrest.from(USER_CATEGORIES_TABLE).insert(
            UserCategoryInsertDto(userId = userId, name = name.trim()),
        ) {
            select(Columns.list("id", "name"))
        }.decodeSingle<UserCategoryDto>()
        return UserCategoryWithWordCount(
            id = inserted.id,
            name = inserted.name,
            wordCount = 0,
        )
    }

    override suspend fun updateCategoryName(categoryId: String, name: String): UserCategoryWithWordCount {
        val trimmed = name.trim()
        val updated = client.postgrest.from(USER_CATEGORIES_TABLE).update(
            update = {
                set("name", trimmed)
            },
            request = {
                filter {
                    eq("id", categoryId)
                }
                select(Columns.list("id", "name"))
            },
        ).decodeList<UserCategoryDto>()
        val row = updated.firstOrNull()
            ?: error("user_categories update matched 0 rows for id=$categoryId")
        return UserCategoryWithWordCount(
            id = row.id,
            name = row.name,
            wordCount = 0,
        )
    }

    override suspend fun deleteCategory(categoryId: String) {
        val deleted = client.postgrest.from(USER_CATEGORIES_TABLE).delete {
            filter {
                eq("id", categoryId)
            }
            select(Columns.list("id"))
        }.decodeList<DeletedUserCategoryIdRow>()
        if (deleted.isEmpty()) {
            error("user_categories delete matched 0 rows for id=$categoryId")
        }
    }

    companion object {
        private const val USER_CATEGORIES_TABLE = "user_categories"
        private const val USER_WORDS_TABLE = "user_words"
    }
}