package com.example.wordpracticeapp.domain.language

import com.example.wordpracticeapp.common.base.BaseUseCase
import com.example.wordpracticeapp.deviceLanguageCode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class GetUiLanguageUseCaseImpl(
    private val repository: UiLanguageRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, UiLanguage>(coroutineContext) {
    override fun execute(params: Unit): Flow<UiLanguage> = flow {
        val saved = repository.get()
        emit(saved ?: DefaultUiLanguage.forDeviceLocale(deviceLanguageCode()))
    }
}