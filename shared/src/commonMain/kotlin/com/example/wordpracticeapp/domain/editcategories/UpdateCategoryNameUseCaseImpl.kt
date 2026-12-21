package com.example.wordpracticeapp.domain.editcategories

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

data class UpdateCategoryNameParams(
    val categoryId: String,
    val name: String,
)

class UpdateCategoryNameUseCaseImpl(
    private val repository: EditCategoriesRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<UpdateCategoryNameParams, UserCategoryWithWordCount>(coroutineContext) {
    override fun execute(params: UpdateCategoryNameParams): Flow<UserCategoryWithWordCount> = flow {
        emit(
            repository.updateCategoryName(
                categoryId = params.categoryId,
                name = params.name,
            ),
        )
    }
}
