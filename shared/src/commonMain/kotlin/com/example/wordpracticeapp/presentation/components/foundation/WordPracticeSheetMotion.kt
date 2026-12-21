package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

object WordPracticeSheetMotion {
    const val SCRIM_ENTER_MS = 400
    const val SCRIM_EXIT_MS = 300
    const val SHEET_ENTER_MS = 560
    const val SHEET_EXIT_MS = 400
    const val EXIT_HOLD_MS = 420L
}

@Composable
fun WordPracticeAnimatedBottomSheet(
    visible: Boolean,
    onScrimClick: () -> Unit,
    modifier: Modifier = Modifier,
    scrimEnabled: Boolean = true,
    sheetBackground: Color = WordPracticeTheme.colors.surface,
    content: @Composable BoxScope.() -> Unit,
) {
    val colors = WordPracticeTheme.colors
    val sheetShape = RoundedCornerShape(
        topStart = WordPracticeRadii.xl,
        topEnd = WordPracticeRadii.xl,
    )
    Box(modifier = modifier.fillMaxSize()) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(durationMillis = WordPracticeSheetMotion.SCRIM_ENTER_MS)),
            exit = fadeOut(tween(durationMillis = WordPracticeSheetMotion.SCRIM_EXIT_MS)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colors.sheetScrim)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        enabled = scrimEnabled,
                        role = Role.Button,
                        onClick = onScrimClick,
                    ),
            )
        }
        AnimatedVisibility(
            visible = visible,
            enter = slideInVertically(
                initialOffsetY = { fullHeight -> fullHeight },
                animationSpec = tween(
                    durationMillis = WordPracticeSheetMotion.SHEET_ENTER_MS,
                    easing = FastOutSlowInEasing,
                ),
            ),
            exit = slideOutVertically(
                targetOffsetY = { fullHeight -> fullHeight },
                animationSpec = tween(
                    durationMillis = WordPracticeSheetMotion.SHEET_EXIT_MS,
                    easing = FastOutSlowInEasing,
                ),
            ),
            modifier = Modifier.align(Alignment.BottomCenter),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(sheetShape)
                    .background(sheetBackground)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {},
                    ),
                content = content,
            )
        }
    }
}
