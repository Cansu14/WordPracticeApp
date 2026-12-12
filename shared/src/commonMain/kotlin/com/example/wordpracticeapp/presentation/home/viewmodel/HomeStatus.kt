package com.example.wordpracticeapp.presentation.home.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.home.HomeLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryLaunch

@Immutable
sealed interface HomeStatus {
    data object Loading : HomeStatus

    data class Ready(val content: HomeReadyContent) : HomeStatus

    data class Error(val error: HomeLoadError) : HomeStatus
}

@Immutable
data class HomeReadyContent(
    val dailyPracticeCount: Int,
    val wordOfTheDayPoolWordId: String,
    val wordOfTheDayTerm: String,
    val wordOfTheDayTranslation: String,
    val wotdInMyWords: Boolean,
    val recentWords: List<HomeRecentWord>,
    val wotdToggleInFlight: Boolean = false,
    val deletingWordIds: Set<String> = emptySet(),
    val setCategoryLaunch: SetCategoryLaunch? = null,
    val actionError: WordActionError? = null,
)

@Immutable
data class HomeRecentWord(
    val id: String,
    val term: String,
    val translation: String,
    val categoryName: String?,
    val categoryId: String? = null,
    val sourcePoolWordId: String? = null,
)