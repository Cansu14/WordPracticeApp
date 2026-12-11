package com.example.wordpracticeapp.domain.editcategories

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

data class CreateUserCategoryParams(
    val name: String,
)

class CreateUserCategoryUseCaseImpl(
    private val repository: EditCategoriesRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<CreateUserCategoryParams, UserCategoryWithWordCount>(coroutineContext) {
    override fun execute(params: CreateUserCategoryParams): Flow<UserCategoryWithWordCount> = flow {
        emit(repository.createCategory(params.name))
    }
}