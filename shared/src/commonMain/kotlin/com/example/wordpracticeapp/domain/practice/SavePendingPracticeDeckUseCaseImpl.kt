package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class SavePendingPracticeDeckUseCaseImpl(
    private val repository: PracticeGameplayRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<PracticeDeck, Unit>(coroutineContext) {
    override fun execute(params: PracticeDeck): Flow<Unit> = flow {
        repository.savePendingDeck(params)
        emit(Unit)
    }
}
