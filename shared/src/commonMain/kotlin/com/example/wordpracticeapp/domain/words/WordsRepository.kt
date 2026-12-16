package com.example.wordpracticeapp.domain.words

import com.example.wordpracticeapp.domain.addword.CreatedUserWord
import com.example.wordpracticeapp.domain.addword.WordTranslationResolveResult

interface WordsRepository {
    suspend fun listLibraryCategories(): List<LibraryCategory>

    suspend fun getWordsLibrary(): WordsLibrary

    suspend fun resolveWordTranslation(term: String, persist: Boolean): WordTranslationResolveResult

    suspend fun createUserWord(
        term: String,
        translation: String?,
        categoryId: String?,
        sourcePoolWordId: String?,
    ): CreatedUserWord
}