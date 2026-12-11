package com.example.wordpracticeapp.domain.editcategories

import com.example.wordpracticeapp.common.base.BaseUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext

class LoadEditCategoriesUseCaseImpl(
    private val repository: EditCategoriesRepository,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<Unit, List<UserCategoryWithWordCount>>(coroutineContext) {
    override fun execute(params: Unit): Flow<List<UserCategoryWithWordCount>> = flow {
        emit(repository.listCategoriesWithWordCounts())
    }
}