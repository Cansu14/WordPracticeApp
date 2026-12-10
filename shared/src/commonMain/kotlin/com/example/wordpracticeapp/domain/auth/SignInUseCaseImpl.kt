package com.example.wordpracticeapp.domain.auth

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

data class SignInUseCaseParams(
    val email: String,
    val password: String,
)

class SignInUseCaseImpl(
    private val authRepository: AuthRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<SignInUseCaseParams, AuthUser>(coroutineContext) {
    override fun execute(params: SignInUseCaseParams): Flow<AuthUser> = flow {
        emit(authRepository.signIn(params.email, params.password))
    }
}