package com.example.wordpracticeapp.domain.notifications

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class GetNotificationPreferencesUseCaseImpl(
    private val repository: NotificationPreferencesRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, Boolean>(coroutineContext) {
    override fun execute(params: Unit): Flow<Boolean> = flow {
        emit(repository.areEnabled())
    }
}
