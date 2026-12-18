package com.example.wordpracticeapp.presentation.practice.gameplay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeGameplayFooter(
    buttonLabel: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showArrow: Boolean = false,
    enabled: Boolean = true,
) {
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.bg)
            .navigationBarsPadding()
            .padding(horizontal = WordPracticeDimens.screenHorizontal)
            .padding(
                top = WordPracticeSpacing.space2,
                bottom = WordPracticeDimens.practiceGameplayFooterBottom,
            ),
    ) {
        WordPracticeButterButton(
            text = buttonLabel,
            onClick = onClick,
            enabled = enabled,
            prominentShadow = true,
            trailingIcon = if (showArrow) {
                { tint -> WordPracticeGameplayArrowIcon(tint = tint) }
            } else {
                null
            },
        )
    }
}
