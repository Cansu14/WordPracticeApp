package com.example.wordpracticeapp.domain.auth

import com.example.wordpracticeapp.common.base.BaseUseCase
import com.example.wordpracticeapp.domain.language.GetUiLanguageUseCaseImpl
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

data class SignUpUseCaseParams(
    val email: String,
    val password: String,
)

class SignUpUseCaseImpl(
    private val authRepository: AuthRepository,
    private val getUiLanguage: GetUiLanguageUseCaseImpl,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<SignUpUseCaseParams, SignUpResult>(coroutineContext) {
    override fun execute(params: SignUpUseCaseParams): Flow<SignUpResult> = flow {
        val uiLanguageCode = getUiLanguage(Unit).first().code
        emit(
            authRepository.signUp(
                email = params.email,
                password = params.password,
                uiLanguageCode = uiLanguageCode,
            ),
        )
    }
}