package com.example.wordpracticeapp.domain.editcategories

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

data class DeleteUserCategoryParams(val categoryId: String)

class DeleteUserCategoryUseCaseImpl(
    private val repository: EditCategoriesRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<DeleteUserCategoryParams, Unit>(coroutineContext) {
    override fun execute(params: DeleteUserCategoryParams): Flow<Unit> = flow {
        repository.deleteCategory(params.categoryId)
        emit(Unit)
    }
}