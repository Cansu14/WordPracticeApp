package com.example.wordpracticeapp.domain.home

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class EnsureDemoPreviewUseCaseImpl(
    private val homeRepository: HomeRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, Unit>(coroutineContext) {
    override fun execute(params: Unit): Flow<Unit> = flow {
        homeRepository.ensureDemoPreviewData()
        emit(Unit)
    }
}