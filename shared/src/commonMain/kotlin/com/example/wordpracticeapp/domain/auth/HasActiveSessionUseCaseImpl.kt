package com.example.wordpracticeapp.domain.auth

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class HasActiveSessionUseCaseImpl(
    private val repository: AuthRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, Boolean>(coroutineContext) {
    override fun execute(params: Unit): Flow<Boolean> = flow {
        emit(repository.hasActiveSession())
    }
}