package com.example.wordpracticeapp.domain.profile

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class UpdateDisplayNameUseCaseImpl(
    private val repository: ProfileRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<String, Unit>(coroutineContext) {
    override fun execute(params: String): Flow<Unit> = flow {
        val displayName = params.trim()
        require(displayName.isNotEmpty()) { "Display name is required" }
        repository.updateDisplayName(displayName)
        emit(Unit)
    }
}