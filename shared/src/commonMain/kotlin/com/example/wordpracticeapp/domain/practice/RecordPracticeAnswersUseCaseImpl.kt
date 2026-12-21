package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import com.example.wordpracticeapp.domain.library.UserWordsChangeNotifier
import com.example.wordpracticeapp.domain.mastery.WordMasteryRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

/**
 * Persists graded Check results for Profile correct/wrong totals without bumping
 * Home today's practice (that happens only on [FinishPracticeSessionUseCaseImpl]),
 * and applies per-word mastery deltas for library card rings.
 */
class RecordPracticeAnswersUseCaseImpl(
    private val practiceHistoryRepository: PracticeHistoryRepository,
    private val wordMasteryRepository: WordMasteryRepository,
    private val practiceStatsChangeNotifier: PracticeStatsChangeNotifier,
    private val userWordsChangeNotifier: UserWordsChangeNotifier,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<RecordPracticeAnswersParams, Unit>(coroutineContext) {
    override fun execute(params: RecordPracticeAnswersParams): Flow<Unit> = flow {
        val correct = params.correctCount.coerceAtLeast(0)
        val wrong = params.wrongCount.coerceAtLeast(0)
        val grades = params.masteryGrades.filter { it.wordId.isNotBlank() }
        if (correct == 0 && wrong == 0 && grades.isEmpty()) {
            emit(Unit)
            return@flow
        }
        if (correct > 0 || wrong > 0) {
            practiceHistoryRepository.recordGradedAnswers(
                correctCount = correct,
                wrongCount = wrong,
            )
            practiceStatsChangeNotifier.notifyPracticeStatsChanged()
        }
        if (grades.isNotEmpty()) {
            wordMasteryRepository.applyGrades(grades)
            userWordsChangeNotifier.notifyUserWordsChanged()
        }
        emit(Unit)
    }
}
