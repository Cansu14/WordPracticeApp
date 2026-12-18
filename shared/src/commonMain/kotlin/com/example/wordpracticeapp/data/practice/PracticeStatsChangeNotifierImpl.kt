package com.example.wordpracticeapp.data.practice

import com.example.wordpracticeapp.domain.practice.PracticeStatsChangeNotifier
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class PracticeStatsChangeNotifierImpl : PracticeStatsChangeNotifier {
    // replay so Home/Profile still refresh if their ViewModel starts after finish.
    private val events = MutableSharedFlow<Unit>(
        replay = 1,
        extraBufferCapacity = 1,
    )

    override fun notifyPracticeStatsChanged() {
        events.tryEmit(Unit)
    }

    override fun observe(): Flow<Unit> = events.asSharedFlow()
}
