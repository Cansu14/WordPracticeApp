package com.example.wordpracticeapp.data.practice

import com.example.wordpracticeapp.data.cache.ScreenDataCacheStore
import com.example.wordpracticeapp.domain.practice.PracticeStatsChangeNotifier
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

internal class PracticeStatsChangeNotifierImpl(
    private val screenDataCache: ScreenDataCacheStore,
) : PracticeStatsChangeNotifier {
    // replay so Home/Profile still refresh if their ViewModel starts after finish.
    private val events = MutableSharedFlow<Unit>(
        replay = 1,
        extraBufferCapacity = 1,
    )

    override fun notifyPracticeStatsChanged() {
        screenDataCache.clearTabCaches()
        events.tryEmit(Unit)
    }

    override fun observe(): Flow<Unit> = events.asSharedFlow()
}
