package com.example.wordpracticeapp.domain.addword

import com.example.wordpracticeapp.common.base.BaseUseCase
import com.example.wordpracticeapp.domain.words.WordsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class ResolveWordTranslationUseCaseImpl(
    private val repository: WordsRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<ResolveWordTranslationParams, WordTranslationResolveResult>(coroutineContext) {
    override fun execute(params: ResolveWordTranslationParams): Flow<WordTranslationResolveResult> = flow {
        emit(
            repository.resolveWordTranslation(
                term = params.term,
                persist = params.persist,
            ),
        )
    }
}
