package com.example.wordpracticeapp.presentation.practice.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeFilterCardsIcon
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeOpacities
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.heroCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.softCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun PracticeSessionHeroCard(
    onFilterCardsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    val filterShape = RoundedCornerShape(WordPracticeRadii.lg)
    val cardPadding = WordPracticeDimens.practiceHeroCardPadding
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(WordPracticeDimens.practiceHeroCardMinHeight)
            .heroCard()
            .clip(shape)
            .background(colors.heroBg),
    ) {
        PracticeSessionHeroDecorations()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(cardPadding),
        ) {
            Text(
                text = strings.practiceHeroEyebrow,
                style = WordPracticeTypography.homeWotdEyebrow,
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                PracticeSessionCardsIllustration()
            }
            Text(
                text = strings.practiceHeroSessionTitle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = WordPracticeDimens.practiceHeroSessionTitleTop),
                style = WordPracticeTypography.practiceHeroSessionTitle,
            )
            Row(
                modifier = Modifier
                    .padding(top = WordPracticeSpacing.space4)
                    .fillMaxWidth()
                    .height(WordPracticeDimens.primaryButtonHeight)
                    .clip(filterShape)
                    .background(colors.practiceHeroFilterButtonBackground, filterShape)
                    .border(
                        width = WordPracticeDimens.fieldBorderWidth,
                        color = colors.heroText,
                        shape = filterShape,
                    )
                    .clickable(role = Role.Button, onClick = onFilterCardsClick),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                WordPracticeFilterCardsIcon(
                    tint = colors.heroText,
                    modifier = Modifier.size(WordPracticeDimens.practiceHeroFilterIconSize),
                )
                Text(
                    text = strings.practiceFilterCardsLabel,
                    modifier = Modifier.padding(start = WordPracticeSpacing.space2),
                    style = WordPracticeTypography.practiceHeroFilterLabel,
                )
            }
        }
    }
}

@Composable
private fun BoxScope.PracticeSessionHeroDecorations() {
    val colors = WordPracticeTheme.colors
    Box(
        modifier = Modifier
            .align(Alignment.TopStart)
            .offset(x = (-32).dp, y = (-28).dp)
            .size(WordPracticeDimens.practiceHeroDecorationTopStart)
            .clip(CircleShape)
            .background(colors.heroChip.copy(alpha = WordPracticeOpacities.homeHeroChipDecoration)),
    )
    Box(
        modifier = Modifier
            .align(Alignment.CenterEnd)
            .offset(x = 24.dp, y = (-40).dp)
            .size(WordPracticeDimens.practiceHeroDecorationMidEnd)
            .clip(CircleShape)
            .background(colors.heroText.copy(alpha = WordPracticeOpacities.homeHeroButtonDecoration)),
    )
    Box(
        modifier = Modifier
            .align(Alignment.BottomEnd)
            .offset(x = 40.dp, y = 48.dp)
            .size(WordPracticeDimens.practiceHeroDecorationLarge)
            .clip(CircleShape)
            .background(colors.heroChip.copy(alpha = WordPracticeOpacities.homeHeroChipDecoration)),
    )
    Box(
        modifier = Modifier
            .align(Alignment.BottomEnd)
            .offset(x = (-64).dp, y = 20.dp)
            .size(WordPracticeDimens.practiceHeroDecorationSmall)
            .clip(CircleShape)
            .background(colors.heroButton.copy(alpha = WordPracticeOpacities.homeHeroButtonDecoration)),
    )
}

@Composable
private fun PracticeSessionCardsIllustration(modifier: Modifier = Modifier) {
    val colors = WordPracticeTheme.colors
    val cardShape = RoundedCornerShape(WordPracticeDimens.practiceHeroStackCardRadius)
    Box(
        modifier = modifier.size(
            width = WordPracticeDimens.practiceHeroIllustrationWidth,
            height = WordPracticeDimens.practiceHeroIllustrationHeight,
        ),
        contentAlignment = Alignment.Center,
    ) {
        PracticeStackCard(
            modifier = Modifier.stackCardLayer(
                offsetX = WordPracticeDimens.practiceHeroBackCardOffsetX,
                offsetY = WordPracticeDimens.practiceHeroBackCardOffsetY,
                rotationZ = WordPracticeDimens.practiceHeroBackCardRotation,
            ),
            width = WordPracticeDimens.practiceHeroBackCardWidth,
            height = WordPracticeDimens.practiceHeroBackCardHeight,
            shape = cardShape,
            backgroundColor = colors.practiceHeroStackBackCardBackground,
            borderColor = colors.practiceHeroStackBackCardBorderColor,
        )
        PracticeStackCard(
            modifier = Modifier.stackCardLayer(
                offsetX = WordPracticeDimens.practiceHeroMiddleCardOffsetX,
                offsetY = WordPracticeDimens.practiceHeroMiddleCardOffsetY,
                rotationZ = WordPracticeDimens.practiceHeroMiddleCardRotation,
            ),
            width = WordPracticeDimens.practiceHeroMiddleCardWidth,
            height = WordPracticeDimens.practiceHeroMiddleCardHeight,
            shape = cardShape,
            backgroundColor = colors.heroButton,
        )
        Box(
            modifier = Modifier
                .stackCardLayer(
                    offsetX = WordPracticeDimens.practiceHeroFrontCardOffsetX,
                    offsetY = WordPracticeDimens.practiceHeroFrontCardOffsetY,
                    rotationZ = WordPracticeDimens.practiceHeroFrontCardRotation,
                )
                .size(
                    width = WordPracticeDimens.practiceHeroFrontCardWidth,
                    height = WordPracticeDimens.practiceHeroFrontCardHeight,
                )
                .softCard()
                .clip(cardShape)
                .background(colors.practiceHeroStackFrontCardBackground)
                .border(
                    width = WordPracticeDimens.fieldBorderWidth,
                    color = colors.practiceHeroStackFrontCardBorderColor,
                    shape = cardShape,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "?",
                style = WordPracticeTypography.practiceHeroStackQuestionMark,
                color = colors.practiceHeroStackQuestionMarkColor,
            )
        }
    }
}

private fun Modifier.stackCardLayer(
    offsetX: Dp,
    offsetY: Dp,
    rotationZ: Float,
): Modifier = this
    .offset(x = offsetX, y = offsetY)
    .graphicsLayer {
        this.rotationZ = rotationZ
        transformOrigin = TransformOrigin.Center
    }

@Composable
private fun PracticeStackCard(
    width: Dp,
    height: Dp,
    shape: RoundedCornerShape,
    backgroundColor: Color,
    modifier: Modifier = Modifier,
    borderColor: Color? = null,
) {
    Box(
        modifier = modifier
            .size(width = width, height = height)
            .clip(shape)
            .background(backgroundColor)
            .then(
                if (borderColor != null) {
                    Modifier.border(
                        width = WordPracticeDimens.fieldBorderWidth,
                        color = borderColor,
                        shape = shape,
                    )
                } else {
                    Modifier
                },
            ),
    )
}

private const val PRACTICE_HERO_CARD_PREVIEW_HEIGHT_DP = 420

@Preview(
    name = "Practice hero card — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_HERO_CARD_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_LIGHT,
)
@Composable
internal fun PracticeSessionHeroCardPreviewLight() {
    PracticeSessionHeroCardPreview(dark = false)
}

@Preview(
    name = "Practice hero card — dark",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_HERO_CARD_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_DARK,
)
@Composable
internal fun PracticeSessionHeroCardPreviewDark() {
    PracticeSessionHeroCardPreview(dark = true)
}

@Composable
private fun PracticeSessionHeroCardPreview(dark: Boolean) {
    PracticePreviewTheme(dark = dark) {
        val colors = WordPracticeTheme.colors
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.bg)
                .padding(
                    horizontal = WordPracticeDimens.screenHorizontal,
                    vertical = WordPracticeSpacing.space4,
                ),
        ) {
            PracticeSessionHeroCard(onFilterCardsClick = {})
        }
    }
}