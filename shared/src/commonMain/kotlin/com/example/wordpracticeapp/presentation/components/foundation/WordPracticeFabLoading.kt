package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.fabButton
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

/** Shimmer placeholder matching [WordPracticeFab] size and shadow (Words loading). */
@Composable
fun WordPracticeFabLoading(
    modifier: Modifier = Modifier,
) {
    WordPracticeShimmerBone(
        modifier = modifier
            .size(WordPracticeDimens.fabSize)
            .fabButton(),
        shape = CircleShape,
    )
}

@Preview(name = "FAB loading", showBackground = true)
@Composable
private fun WordPracticeFabLoadingPreview() {
    WordPracticeTheme {
        WordPracticeShimmerHost {
            WordPracticeFabLoading()
        }
    }
}