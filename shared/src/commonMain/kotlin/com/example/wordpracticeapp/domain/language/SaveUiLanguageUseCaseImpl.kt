package com.example.wordpracticeapp.domain.language

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class SaveUiLanguageUseCaseImpl(
    private val repository: UiLanguageRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<UiLanguage, Unit>(coroutineContext) {
    override fun execute(params: UiLanguage): Flow<Unit> = flow {
        repository.save(params)
        emit(Unit)
    }
}