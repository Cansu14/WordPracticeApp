package com.example.wordpracticeapp.data.words

import com.example.wordpracticeapp.data.cache.ScreenDataCacheStore
import com.example.wordpracticeapp.domain.addword.CreatedUserWord
import com.example.wordpracticeapp.domain.addword.WordTranslationResolveResult
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.WordsLibrary
import com.example.wordpracticeapp.domain.words.WordsRepository

internal class CachingWordsRepository(
    private val delegate: SupabaseWordsRepository,
    private val cache: ScreenDataCacheStore,
) : WordsRepository {
    override suspend fun listLibraryCategories(forceRefresh: Boolean): List<LibraryCategory> {
        if (!forceRefresh) {
            cache.readLibraryCategories()?.let { return it }
            cache.readWordsLibrary()?.categories?.let { return it }
        }
        val remote = delegate.listLibraryCategories()
        cache.writeLibraryCategories(remote)
        return remote
    }

    override suspend fun getWordsLibrary(forceRefresh: Boolean): WordsLibrary {
        if (!forceRefresh) {
            cache.readWordsLibrary()?.let { return it }
        }
        val remote = delegate.getWordsLibrary()
        cache.writeWordsLibrary(remote)
        return remote
    }

    override suspend fun resolveWordTranslation(
        term: String,
        persist: Boolean,
    ): WordTranslationResolveResult = delegate.resolveWordTranslation(term, persist)

    override suspend fun createUserWord(
        term: String,
        translation: String?,
        categoryId: String?,
        sourcePoolWordId: String?,
        note: String?,
    ): CreatedUserWord {
        val created = delegate.createUserWord(
            term = term,
            translation = translation,
            categoryId = categoryId,
            sourcePoolWordId = sourcePoolWordId,
            note = note,
        )
        cache.clearTabCaches()
        return created
    }
}