package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class SavePendingPracticeResultUseCaseImpl(
    private val repository: PracticeGameplayRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<PracticeSessionResult, Unit>(coroutineContext) {
    override fun execute(params: PracticeSessionResult): Flow<Unit> = flow {
        repository.savePendingResult(params)
        emit(Unit)
    }
}
