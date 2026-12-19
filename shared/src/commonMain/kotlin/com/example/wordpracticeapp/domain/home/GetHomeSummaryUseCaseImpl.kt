package com.example.wordpracticeapp.domain.home

import com.example.wordpracticeapp.common.base.BaseUseCase
import com.example.wordpracticeapp.domain.cache.CachedFetchParams
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class GetHomeSummaryUseCaseImpl(
    private val homeRepository: HomeRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<CachedFetchParams, HomeSummary>(coroutineContext) {
    override fun execute(params: CachedFetchParams): Flow<HomeSummary> = flow {
        emit(homeRepository.getHomeSummary(forceRefresh = params.forceRefresh))
    }
}