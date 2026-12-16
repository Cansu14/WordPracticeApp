package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeSearchFieldLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(WordPracticeDimens.searchHeight)
            .clip(RoundedCornerShape(WordPracticeDimens.searchFieldLoadingRadius))
            .background(colors.wordsSearchFieldBackground)
            .padding(horizontal = WordPracticeSpacing.space4),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        WordPracticeShimmerBone(
            modifier = Modifier.size(WordPracticeDimens.searchFieldLoadingIconSize),
            shape = CircleShape,
        )
        WordPracticeShimmerBone(
            modifier = Modifier
                .width(WordPracticeDimens.searchFieldLoadingTextWidth)
                .height(WordPracticeDimens.searchFieldLoadingTextHeight),
        )
    }
}