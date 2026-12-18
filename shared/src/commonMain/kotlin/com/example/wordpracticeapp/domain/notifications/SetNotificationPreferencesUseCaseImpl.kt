package com.example.wordpracticeapp.domain.notifications

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class SetNotificationPreferencesUseCaseImpl(
    private val repository: NotificationPreferencesRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Boolean, Unit>(coroutineContext) {
    override fun execute(params: Boolean): Flow<Unit> = flow {
        repository.setEnabled(params)
        emit(Unit)
    }
}
