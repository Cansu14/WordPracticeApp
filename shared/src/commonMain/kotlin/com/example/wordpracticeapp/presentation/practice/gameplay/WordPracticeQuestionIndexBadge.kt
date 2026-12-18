package com.example.wordpracticeapp.presentation.practice.gameplay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordPracticeQuestionIndexBadge(
    index: Int,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    Box(
        modifier = modifier
            .size(WordPracticeDimens.practiceGameplayIndexBadgeSize)
            .clip(CircleShape)
            .background(colors.primaryContainer),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = index.toString(),
            style = WordPracticeTypography.wordsCountBadge,
            color = colors.onPrimaryContainer,
        )
    }
}

@Preview(name = "Question index badge", showBackground = true)
@Composable
private fun WordPracticeQuestionIndexBadgePreview() {
    PracticePreviewTheme(dark = false) {
        WordPracticeQuestionIndexBadge(index = 1)
    }
}
