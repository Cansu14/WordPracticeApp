package com.example.wordpracticeapp.domain.words

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetLibraryCategoriesUseCaseImpl(
    private val wordsRepository: WordsRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, List<LibraryCategory>>(coroutineContext) {
    override fun execute(params: Unit): Flow<List<LibraryCategory>> = flow {
        emit(wordsRepository.listLibraryCategories())
    }
}