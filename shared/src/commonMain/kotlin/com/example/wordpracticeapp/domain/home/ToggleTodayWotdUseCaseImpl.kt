package com.example.wordpracticeapp.domain.home

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

data class ToggleTodayWotdParams(
    val addToMyWords: Boolean,
)

class ToggleTodayWotdUseCaseImpl(
    private val homeRepository: HomeRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<ToggleTodayWotdParams, Unit>(coroutineContext) {
    override fun execute(params: ToggleTodayWotdParams): Flow<Unit> = flow {
        if (params.addToMyWords) {
            homeRepository.addTodayWotdToMyWords()
        } else {
            homeRepository.removeTodayWotdFromMyWords()
        }
        emit(Unit)
    }
}