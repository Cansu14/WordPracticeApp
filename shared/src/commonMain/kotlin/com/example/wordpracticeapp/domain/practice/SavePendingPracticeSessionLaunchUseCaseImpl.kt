package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class SavePendingPracticeSessionLaunchUseCaseImpl(
    private val repository: PracticeSetupRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<PracticeSessionLaunch, Unit>(coroutineContext) {
    override fun execute(params: PracticeSessionLaunch): Flow<Unit> = flow {
        repository.savePendingSessionLaunch(params)
        emit(Unit)
    }
}