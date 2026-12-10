package com.example.wordpracticeapp.domain.appearance

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class SaveAppearanceUseCaseImpl(
    private val repo: AppearanceRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<AppearanceMode, Unit>(coroutineContext) {
    override fun execute(params: AppearanceMode): Flow<Unit> = flow {
        repo.save(params)
        emit(Unit)
    }
}