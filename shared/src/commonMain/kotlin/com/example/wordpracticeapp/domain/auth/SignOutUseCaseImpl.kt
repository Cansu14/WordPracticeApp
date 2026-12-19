package com.example.wordpracticeapp.domain.auth

import com.example.wordpracticeapp.common.base.BaseUseCase
import com.example.wordpracticeapp.domain.cache.UserScreenCacheRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class SignOutUseCaseImpl(
    private val authRepository: AuthRepository,
    private val userScreenCacheRepository: UserScreenCacheRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, Unit>(coroutineContext) {
    override fun execute(params: Unit): Flow<Unit> = flow {
        authRepository.signOut()
        userScreenCacheRepository.clearTabCaches()
        emit(Unit)
    }
}