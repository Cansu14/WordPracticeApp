package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class GetPracticeSessionConfigUseCaseImpl(
    private val repository: PracticeSetupRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, PracticeSessionConfig>(coroutineContext) {
    override fun execute(params: Unit): Flow<PracticeSessionConfig> = flow {
        emit(repository.getSessionConfig())
    }
}