package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

/**
 * Persists a daily practice completion (Home today's count). Profile correct/wrong
 * are recorded earlier via [RecordPracticeAnswersUseCaseImpl] on each Check.
 * Keeps the in-memory result for the finish screen.
 */
class FinishPracticeSessionUseCaseImpl(
    private val practiceHistoryRepository: PracticeHistoryRepository,
    private val practiceGameplayRepository: PracticeGameplayRepository,
    private val practiceStatsChangeNotifier: PracticeStatsChangeNotifier,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<PracticeSessionResult, Unit>(coroutineContext) {
    override fun execute(params: PracticeSessionResult): Flow<Unit> = flow {
        val recorded = runCatching {
            practiceHistoryRepository.completeSession(params)
        }
        practiceGameplayRepository.savePendingResult(params)
        if (recorded.isSuccess) {
            practiceStatsChangeNotifier.notifyPracticeStatsChanged()
        }
        emit(Unit)
    }
}
