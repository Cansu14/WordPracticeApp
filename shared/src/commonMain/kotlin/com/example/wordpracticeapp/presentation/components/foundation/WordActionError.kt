package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.runtime.Immutable
import kotlin.time.Duration.Companion.seconds

/** Transient bottom banner for failed word/category mutations. */
@Immutable
sealed interface WordActionError {
    data object AddFailed : WordActionError

    data object RemoveFailed : WordActionError

    data class DeleteFailed(val wordId: String) : WordActionError

    data class DeleteCategoryFailed(val categoryId: String) : WordActionError

    data object StartPracticeFailed : WordActionError
}

val WordActionErrorVisibleDuration = 3.seconds
