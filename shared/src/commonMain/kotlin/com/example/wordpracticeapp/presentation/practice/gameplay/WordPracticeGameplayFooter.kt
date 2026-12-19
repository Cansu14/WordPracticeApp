package com.example.wordpracticeapp.presentation.practice.gameplay

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBottomAction

@Composable
fun WordPracticeGameplayFooter(
    buttonLabel: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showArrow: Boolean = false,
    enabled: Boolean = true,
) {
    WordPracticeScreenBottomAction(
        text = buttonLabel,
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        prominentShadow = true,
        trailingIcon = if (showArrow) {
            { tint -> WordPracticeGameplayArrowIcon(tint = tint) }
        } else {
            null
        },
    )
}
