package com.example.wordpracticeapp.domain.library

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlin.coroutines.CoroutineContext

class ObserveUserWordsChangesUseCaseImpl(
    private val userWordsChangeNotifier: UserWordsChangeNotifier,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, Unit>(coroutineContext) {
    override fun execute(params: Unit): Flow<Unit> = userWordsChangeNotifier.observe()
}