package com.example.wordpracticeapp.domain.appearance

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class GetAppearanceUseCaseImpl(
    private val repo: AppearanceRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, AppearanceMode>(coroutineContext) {
    override fun execute(params: Unit): Flow<AppearanceMode> = flow {
        emit(repo.get() ?: AppearanceMode.Default)
    }
}