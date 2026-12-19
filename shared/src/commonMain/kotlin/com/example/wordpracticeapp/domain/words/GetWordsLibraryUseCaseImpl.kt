package com.example.wordpracticeapp.domain.words

import com.example.wordpracticeapp.common.base.BaseUseCase
import com.example.wordpracticeapp.domain.cache.CachedFetchParams
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class GetWordsLibraryUseCaseImpl(
    private val wordsRepository: WordsRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<CachedFetchParams, WordsLibrary>(coroutineContext) {
    override fun execute(params: CachedFetchParams): Flow<WordsLibrary> = flow {
        emit(wordsRepository.getWordsLibrary(forceRefresh = params.forceRefresh))
    }
}