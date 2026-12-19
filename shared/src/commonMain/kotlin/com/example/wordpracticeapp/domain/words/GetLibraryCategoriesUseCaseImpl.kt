package com.example.wordpracticeapp.domain.words

import com.example.wordpracticeapp.common.base.BaseUseCase
import com.example.wordpracticeapp.domain.cache.CachedFetchParams
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetLibraryCategoriesUseCaseImpl(
    private val wordsRepository: WordsRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<CachedFetchParams, List<LibraryCategory>>(coroutineContext) {
    override fun execute(params: CachedFetchParams): Flow<List<LibraryCategory>> = flow {
        emit(wordsRepository.listLibraryCategories(forceRefresh = params.forceRefresh))
    }
}