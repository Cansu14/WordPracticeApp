package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.screenBackButton
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeScreenBackButton(
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    WordPracticeCircleIconButton(
        contentDescription = contentDescription,
        onClick = onClick,
        modifier = modifier,
        containerColor = colors.surface,
        touchSize = WordPracticeDimens.screenBackButtonTouchSize,
        circleSize = WordPracticeDimens.screenBackButtonSize,
        borderColor = colors.border,
        containerModifier = Modifier.screenBackButton(),
        usePressScale = false,
    ) {
        WordPracticeBackChevronIcon(
            tint = colors.text1,
            modifier = Modifier.size(WordPracticeDimens.screenBackIconSize),
        )
    }
}