package com.example.wordpracticeapp.domain.editcategories

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class CreateCategoryThrowableMappingTest {
    @Test
    fun mapsNetworkFailures() {
        val error = RuntimeException("network unreachable").toCreateCategoryError()
        assertEquals(CreateCategoryError.Network, error)
    }

    @Test
    fun mapsDuplicateNameFromMessage() {
        val error = IllegalStateException(
            "duplicate key value violates unique constraint \"user_categories_user_name_unique\"",
        ).toCreateCategoryError()
        assertEquals(CreateCategoryError.DuplicateName, error)
    }

    @Test
    fun mapsUnknownFailures() {
        val cause = IllegalStateException("boom")
        val error = cause.toCreateCategoryError()
        val unknown = assertIs<CreateCategoryError.Unknown>(error)
        assertEquals(cause, unknown.cause)
    }
}