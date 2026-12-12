package com.example.wordpracticeapp.domain.profile

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class GetProfileSummaryUseCaseImpl(
    private val repository: ProfileRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, ProfileSummary>(coroutineContext) {
    override fun execute(params: Unit): Flow<ProfileSummary> = flow {
        emit(repository.getProfileSummary())
    }
}