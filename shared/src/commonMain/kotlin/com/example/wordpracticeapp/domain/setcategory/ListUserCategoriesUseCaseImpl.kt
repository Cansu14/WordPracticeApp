package com.example.wordpracticeapp.domain.setcategory

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class ListUserCategoriesUseCaseImpl(
    private val repository: SetCategoryRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, List<UserCategory>>(coroutineContext) {
    override fun execute(params: Unit): Flow<List<UserCategory>> = flow {
        emit(repository.listCategories())
    }
}