package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

enum class WordPracticeScreenBottomActionStyle {
    Butter,
    Primary,
}

/**
 * Shared screen-bottom add/save action. Callers pass only the label and click handler.
 */
@Composable
fun WordPracticeScreenBottomAction(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
    prominentShadow: Boolean = true,
    showLeadingPlus: Boolean = false,
    labelStyle: TextStyle? = null,
    trailingIcon: (@Composable (Color) -> Unit)? = null,
    style: WordPracticeScreenBottomActionStyle = WordPracticeScreenBottomActionStyle.Butter,
    above: @Composable () -> Unit = {},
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
                bottom = WordPracticeDimens.screenBottomActionBottom,
            ),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        above()
        when (style) {
            WordPracticeScreenBottomActionStyle.Butter -> {
                WordPracticeButterButton(
                    text = text,
                    onClick = onClick,
                    enabled = enabled,
                    loading = loading,
                    showLeadingPlus = showLeadingPlus,
                    labelStyle = labelStyle,
                    prominentShadow = prominentShadow,
                    trailingIcon = trailingIcon,
                )
            }
            WordPracticeScreenBottomActionStyle.Primary -> {
                if (loading) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(WordPracticeDimens.primaryButtonHeight),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(WordPracticeDimens.loginIconSize),
                            color = colors.primary,
                            strokeWidth = WordPracticeDimens.fieldBorderWidth,
                        )
                    }
                } else {
                    WordPracticePrimaryButton(
                        text = text,
                        onClick = onClick,
                        enabled = enabled,
                    )
                }
            }
        }
    }
}

@Composable
fun WordPracticeScreenBottomActionLoading(
    modifier: Modifier = Modifier,
    style: WordPracticeScreenBottomActionStyle = WordPracticeScreenBottomActionStyle.Butter,
) {
    val colors = WordPracticeTheme.colors
    val height = when (style) {
        WordPracticeScreenBottomActionStyle.Butter -> WordPracticeDimens.butterButtonHeight
        WordPracticeScreenBottomActionStyle.Primary -> WordPracticeDimens.primaryButtonHeight
    }
    val shape = when (style) {
        WordPracticeScreenBottomActionStyle.Butter -> RoundedCornerShape(WordPracticeRadii.xl)
        WordPracticeScreenBottomActionStyle.Primary -> RoundedCornerShape(WordPracticeRadii.pill)
    }
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.bg)
            .navigationBarsPadding()
            .padding(horizontal = WordPracticeDimens.screenHorizontal)
            .padding(
                top = WordPracticeSpacing.space2,
                bottom = WordPracticeDimens.screenBottomActionBottom,
            ),
    ) {
        WordPracticeShimmerBone(
            modifier = Modifier
                .fillMaxWidth()
                .height(height),
            shape = shape,
        )
    }
}
