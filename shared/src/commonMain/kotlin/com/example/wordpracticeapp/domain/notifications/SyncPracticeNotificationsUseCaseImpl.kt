package com.example.wordpracticeapp.domain.notifications

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class SyncPracticeNotificationsUseCaseImpl(
    private val scheduler: PracticeNotificationScheduler,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<SyncPracticeNotificationsParams, Unit>(coroutineContext) {
    override fun execute(params: SyncPracticeNotificationsParams): Flow<Unit> = flow {
        scheduler.cancelAll()
        if (!params.enabled) {
            emit(Unit)
            return@flow
        }
        val term = params.wotdTerm?.trim().orEmpty()
        if (term.isNotEmpty()) {
            scheduler.scheduleWordOfTheDay(
                term = term,
                title = params.copy.wotdTitle,
                body = params.copy.wotdBody,
            )
        }
        if (params.dailyPracticeCount < params.dailyGoal) {
            val progress = params.copy.practiceProgressFormat
                .replaceFirst("%d", params.dailyPracticeCount.toString())
                .replaceFirst("%d", params.dailyGoal.toString())
            scheduler.schedulePracticeReminder(
                title = params.copy.practiceTitle,
                body = params.copy.practiceBody,
                progressLabel = progress,
            )
        }
        emit(Unit)
    }
}
