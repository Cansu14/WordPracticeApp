package com.example.wordpracticeapp.domain.words

import com.example.wordpracticeapp.domain.addword.CreatedUserWord
import com.example.wordpracticeapp.domain.addword.WordTranslationResolveResult

interface WordsRepository {
    suspend fun listLibraryCategories(forceRefresh: Boolean = false): List<LibraryCategory>

    suspend fun getWordsLibrary(forceRefresh: Boolean = false): WordsLibrary

    suspend fun resolveWordTranslation(term: String, persist: Boolean): WordTranslationResolveResult

    suspend fun createUserWord(
        term: String,
        translation: String?,
        categoryId: String?,
        sourcePoolWordId: String?,
        note: String? = null,
    ): CreatedUserWord
}