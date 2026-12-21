package com.example.wordpracticeapp.domain.notifications

import com.example.wordpracticeapp.common.base.BaseUseCase
import com.example.wordpracticeapp.domain.home.HomeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class SyncPracticeNotificationsUseCaseImpl(
    private val scheduler: PracticeNotificationScheduler,
    private val homeRepository: HomeRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<SyncPracticeNotificationsParams, Unit>(coroutineContext) {
    override fun execute(params: SyncPracticeNotificationsParams): Flow<Unit> = flow {
        scheduler.cancelAll()
        if (!params.enabled) {
            emit(Unit)
            return@flow
        }
        val wotdFires = LocalNotificationClock.upcomingDailyFires(
            hour = WOTD_HOUR,
            minute = 0,
            count = WOTD_HORIZON_DAYS,
        )
        for (fire in wotdFires) {
            val term = runCatching {
                homeRepository.getWordOfTheDay(fire.utcPracticeDate).term.trim()
            }.getOrNull().orEmpty()
            if (term.isEmpty()) continue
            scheduler.scheduleWordOfTheDayAt(
                id = "wotd_${fire.utcPracticeDate}",
                term = term,
                title = params.copy.wotdTitle,
                body = params.copy.wotdBody,
                year = fire.year,
                month = fire.month,
                day = fire.dayOfMonth,
                hour = fire.hour,
                minute = fire.minute,
            )
        }
        if (params.dailyPracticeCount < params.dailyGoal) {
            val practiceFire = LocalNotificationClock.upcomingDailyFires(
                hour = PRACTICE_HOUR,
                minute = 0,
                count = 1,
            ).firstOrNull()
            if (practiceFire != null) {
                val progress = params.copy.practiceProgressFormat
                    .replaceFirst("%d", params.dailyPracticeCount.toString())
                    .replaceFirst("%d", params.dailyGoal.toString())
                scheduler.schedulePracticeReminderAt(
                    title = params.copy.practiceTitle,
                    body = params.copy.practiceBody,
                    progressLabel = progress,
                    year = practiceFire.year,
                    month = practiceFire.month,
                    day = practiceFire.dayOfMonth,
                    hour = practiceFire.hour,
                    minute = practiceFire.minute,
                )
            }
        }
        emit(Unit)
    }

    private companion object {
        const val WOTD_HOUR = 9
        const val PRACTICE_HOUR = 18
        const val WOTD_HORIZON_DAYS = 7
    }
}
