package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class SavePracticeSessionConfigUseCaseImpl(
    private val repository: PracticeSetupRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<PracticeSessionConfig, Unit>(coroutineContext) {
    override fun execute(params: PracticeSessionConfig): Flow<Unit> = flow {
        repository.saveSessionConfig(params)
        emit(Unit)
    }
}