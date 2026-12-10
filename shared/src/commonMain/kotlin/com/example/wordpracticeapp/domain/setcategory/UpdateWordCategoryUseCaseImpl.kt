package com.example.wordpracticeapp.domain.setcategory

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

data class UpdateWordCategoryParams(
    val wordId: String,
    val categoryId: String?,
)

class UpdateWordCategoryUseCaseImpl(
    private val repository: SetCategoryRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<UpdateWordCategoryParams, Unit>(coroutineContext) {
    override fun execute(params: UpdateWordCategoryParams): Flow<Unit> = flow {
        repository.updateWordCategory(
            wordId = params.wordId,
            categoryId = params.categoryId,
        )
        emit(Unit)
    }
}