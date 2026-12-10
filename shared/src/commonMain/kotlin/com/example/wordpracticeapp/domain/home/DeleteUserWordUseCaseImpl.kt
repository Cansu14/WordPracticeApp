package com.example.wordpracticeapp.domain.home

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

data class DeleteUserWordParams(
    val wordId: String,
)

class DeleteUserWordUseCaseImpl(
    private val homeRepository: HomeRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<DeleteUserWordParams, Unit>(coroutineContext) {
    override fun execute(params: DeleteUserWordParams): Flow<Unit> = flow {
        homeRepository.deleteUserWord(params.wordId)
        emit(Unit)
    }
}