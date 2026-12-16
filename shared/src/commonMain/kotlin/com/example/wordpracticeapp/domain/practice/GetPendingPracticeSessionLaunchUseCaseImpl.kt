package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class GetPendingPracticeSessionLaunchUseCaseImpl(
    private val repository: PracticeSetupRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, PracticeSessionLaunch?>(coroutineContext) {
    override fun execute(params: Unit): Flow<PracticeSessionLaunch?> = flow {
        emit(repository.getPendingSessionLaunch())
    }
}