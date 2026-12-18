package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class GetPendingPracticeDeckUseCaseImpl(
    private val repository: PracticeGameplayRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, PracticeDeck?>(coroutineContext) {
    override fun execute(params: Unit): Flow<PracticeDeck?> = flow {
        emit(repository.getPendingDeck())
    }
}
