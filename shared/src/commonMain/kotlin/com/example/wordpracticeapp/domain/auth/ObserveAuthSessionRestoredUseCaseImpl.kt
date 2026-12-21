package com.example.wordpracticeapp.domain.auth

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.merge
import kotlin.coroutines.CoroutineContext

class ObserveAuthSessionRestoredUseCaseImpl(
    private val authSessionRestoredNotifier: AuthSessionRestoredNotifier,
    private val authRepository: AuthRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, Unit>(coroutineContext) {
    override fun execute(params: Unit): Flow<Unit> = merge(
        authSessionRestoredNotifier.observe(),
        authRepository.observeBecameAuthenticated(),
    )
}
