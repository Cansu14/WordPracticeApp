package com.example.wordpracticeapp.domain.words

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class GetWordsLibraryUseCaseImpl(
    private val wordsRepository: WordsRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, WordsLibrary>(coroutineContext) {
    override fun execute(params: Unit): Flow<WordsLibrary> = flow {
        emit(wordsRepository.getWordsLibrary())
    }
}