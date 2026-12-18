package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class GetPendingPracticeResultUseCaseImpl(
    private val repository: PracticeGameplayRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, PracticeSessionResult?>(coroutineContext) {
    override fun execute(params: Unit): Flow<PracticeSessionResult?> = flow {
        emit(repository.getPendingResult())
    }
}
