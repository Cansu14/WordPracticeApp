package com.example.wordpracticeapp.domain.practice

import kotlinx.coroutines.flow.Flow

interface PracticeStatsChangeNotifier {
    fun notifyPracticeStatsChanged()

    fun observe(): Flow<Unit>
}
