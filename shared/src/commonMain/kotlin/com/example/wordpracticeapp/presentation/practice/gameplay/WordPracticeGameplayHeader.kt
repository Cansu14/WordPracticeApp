package com.example.wordpracticeapp.presentation.practice.gameplay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordPracticeGameplayHeader(
    title: String,
    progress: Float,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    progressLabel: String? = null,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        WordPracticeScreenBackButton(
            contentDescription = strings.navigateBackContentDescription,
            onClick = onBackClick,
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = title,
                    style = WordPracticeTypography.loginTitle,
                    modifier = Modifier.weight(1f),
                )
                if (progressLabel != null) {
                    Text(
                        text = progressLabel,
                        style = WordPracticeTypography.fieldLabel,
                        color = colors.text2,
                    )
                }
            }
            val clamped = progress.coerceIn(0f, 1f)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(WordPracticeDimens.practiceGameplayProgressHeight)
                    .clip(RoundedCornerShape(WordPracticeRadii.pill))
                    .background(colors.ringTrack),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(clamped)
                        .height(WordPracticeDimens.practiceGameplayProgressHeight)
                        .clip(RoundedCornerShape(WordPracticeRadii.pill))
                        .background(colors.primary),
                )
            }
        }
    }
}

@Preview(name = "Gameplay header — light", showBackground = true, widthDp = 390)
@Composable
private fun WordPracticeGameplayHeaderPreview() {
    PracticePreviewTheme(dark = false) {
        WordPracticeGameplayHeader(
            title = "Writing",
            progress = 0.4f,
            progressLabel = "4 / 10",
            onBackClick = {},
            modifier = Modifier.padding(WordPracticeSpacing.space4),
        )
    }
}
