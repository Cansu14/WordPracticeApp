package com.example.wordpracticeapp.presentation.practice.gameplay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

enum class WordPracticeGameplayStatusTone {
    Correct,
    Wrong,
    Unanswered,
}

@Composable
fun WordPracticeGameplayStatusBadge(
    label: String,
    tone: WordPracticeGameplayStatusTone,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val background = when (tone) {
        WordPracticeGameplayStatusTone.Correct -> colors.successContainer
        WordPracticeGameplayStatusTone.Wrong -> colors.favoriteContainer
        WordPracticeGameplayStatusTone.Unanswered -> colors.surfaceAlt
    }
    val content = when (tone) {
        WordPracticeGameplayStatusTone.Correct -> colors.success
        WordPracticeGameplayStatusTone.Wrong -> colors.favorite
        WordPracticeGameplayStatusTone.Unanswered -> colors.text2
    }
    Text(
        text = label,
        style = WordPracticeTypography.fieldHint.copy(fontWeight = FontWeight.Bold),
        color = content,
        modifier = modifier
            .clip(RoundedCornerShape(WordPracticeRadii.pill))
            .background(background)
            .padding(
                horizontal = WordPracticeSpacing.space2,
                vertical = WordPracticeSpacing.space1,
            ),
    )
}

@Composable
fun WordPracticeGameplayStatusBadge(
    label: String,
    correct: Boolean,
    modifier: Modifier = Modifier,
) {
    WordPracticeGameplayStatusBadge(
        label = label,
        tone = if (correct) {
            WordPracticeGameplayStatusTone.Correct
        } else {
            WordPracticeGameplayStatusTone.Wrong
        },
        modifier = modifier,
    )
}
