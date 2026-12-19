package com.example.wordpracticeapp.domain.auth

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlin.coroutines.CoroutineContext

class ObserveAuthSessionRestoredUseCaseImpl(
    private val authSessionRestoredNotifier: AuthSessionRestoredNotifier,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, Unit>(coroutineContext) {
    override fun execute(params: Unit): Flow<Unit> = authSessionRestoredNotifier.observe()
}
