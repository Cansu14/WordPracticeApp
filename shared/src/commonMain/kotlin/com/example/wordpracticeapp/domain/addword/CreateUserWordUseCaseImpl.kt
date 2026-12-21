package com.example.wordpracticeapp.domain.addword

import com.example.wordpracticeapp.common.base.BaseUseCase
import com.example.wordpracticeapp.domain.words.WordsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

data class CreateUserWordParams(
    val term: String,
    val translation: String?,
    val categoryId: String?,
    val sourcePoolWordId: String?,
    val note: String? = null,
)

class CreateUserWordUseCaseImpl(
    private val repository: WordsRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<CreateUserWordParams, CreatedUserWord>(coroutineContext) {
    override fun execute(params: CreateUserWordParams): Flow<CreatedUserWord> = flow {
        emit(
            repository.createUserWord(
                term = params.term,
                translation = params.translation,
                categoryId = params.categoryId,
                sourcePoolWordId = params.sourcePoolWordId,
                note = params.note,
            ),
        )
    }
}