package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

/**
 * Persists graded Check results for Profile correct/wrong totals without bumping
 * Home today's practice (that happens only on [FinishPracticeSessionUseCaseImpl]).
 */
class RecordPracticeAnswersUseCaseImpl(
    private val practiceHistoryRepository: PracticeHistoryRepository,
    private val practiceStatsChangeNotifier: PracticeStatsChangeNotifier,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<RecordPracticeAnswersParams, Unit>(coroutineContext) {
    override fun execute(params: RecordPracticeAnswersParams): Flow<Unit> = flow {
        val correct = params.correctCount.coerceAtLeast(0)
        val wrong = params.wrongCount.coerceAtLeast(0)
        if (correct == 0 && wrong == 0) {
            emit(Unit)
            return@flow
        }
        practiceHistoryRepository.recordGradedAnswers(
            correctCount = correct,
            wrongCount = wrong,
        )
        practiceStatsChangeNotifier.notifyPracticeStatsChanged()
        emit(Unit)
    }
}
