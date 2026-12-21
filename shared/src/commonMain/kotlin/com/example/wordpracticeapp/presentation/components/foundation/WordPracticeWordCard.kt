package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.domain.mastery.WordMastery
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.wordCardMasteryContentDescription
import com.example.wordpracticeapp.presentation.i18n.wordCardMasteryPercentLabel
import com.example.wordpracticeapp.presentation.theme.WordPracticeColorTokens
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.chipIconButton
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.wordCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun WordPracticeWordCard(
    term: String,
    translation: String,
    categoryName: String?,
    deleteContentDescription: String,
    onDeleteClick: () -> Unit,
    deleteEnabled: Boolean,
    deleteInFlight: Boolean = false,
    modifier: Modifier = Modifier,
    note: String? = null,
    masteryScore: Double = 0.0,
    showDelete: Boolean = true,
    onCardClick: (() -> Unit)? = null,
    onCardLongClick: (() -> Unit)? = null,
    cardClickEnabled: Boolean = true,
) {
    val colors = WordPracticeTheme.colors
    val strings = LocalUiStrings.current
    val shape = RoundedCornerShape(WordPracticeRadii.wordCard)
    val cardInteractionSource = remember { MutableInteractionSource() }
    val interactiveCard =
        cardClickEnabled && (onCardClick != null || onCardLongClick != null)
    val displayNote = note?.takeIf { it.isNotBlank() }
    val masteryPercent = WordMastery.displayPercent(masteryScore)
    val masteryLabel = strings.wordCardMasteryPercentLabel(masteryPercent)
    val masteryDescription = strings.wordCardMasteryContentDescription(masteryPercent)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(WordPracticeDimens.homeWordCardMinHeight)
            .wordCard()
            .clip(shape)
            .background(colors.invBg)
            .wordPracticePressScale(cardInteractionSource)
            .then(
                if (interactiveCard) {
                    Modifier.combinedClickable(
                        interactionSource = cardInteractionSource,
                        indication = null,
                        enabled = cardClickEnabled,
                        role = Role.Button,
                        onClick = { onCardClick?.invoke() },
                        onLongClick = onCardLongClick,
                    )
                } else {
                    Modifier
                },
            ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(
                    start = WordPracticeSpacing.space5,
                    end = WordPracticeSpacing.space4,
                    top = WordPracticeDimens.wordCardVerticalPadding,
                    bottom = WordPracticeDimens.wordCardBottomPadding,
                ),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
            verticalAlignment = Alignment.Top,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .fillMaxWidth(),
            ) {
                Text(
                    text = term,
                    style = WordPracticeTypography.wordCardTerm,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = translation,
                    modifier = Modifier.padding(top = 2.dp),
                    style = WordPracticeTypography.wordCardTranslation,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.weight(1f))
                if (displayNote != null) {
                    Text(
                        text = displayNote,
                        style = WordPracticeTypography.wordCardNote,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier.fillMaxHeight(),
            ) {
                if (!categoryName.isNullOrBlank()) {
                    Text(
                        text = categoryName,
                        modifier = Modifier
                            .clip(RoundedCornerShape(WordPracticeRadii.chip))
                            .background(colors.invButton)
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                        style = WordPracticeTypography.wordCardCategory,
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                ) {
                    WordPracticeWordMasteryRing(
                        percent = masteryPercent,
                        percentLabel = masteryLabel,
                        contentDescription = masteryDescription,
                        modifier = Modifier.size(WordPracticeDimens.wordCardMasteryRingSize),
                    )
                    if (showDelete) {
                        WordPracticeCircleIconButton(
                            contentDescription = deleteContentDescription,
                            onClick = onDeleteClick,
                            enabled = deleteEnabled,
                            containerColor = colors.invButton,
                            touchSize = WordPracticeDimens.wordCardDeleteTouchSize,
                            circleSize = WordPracticeDimens.wordCardDeleteCircleSize,
                            containerModifier = Modifier.chipIconButton(),
                        ) {
                            if (deleteInFlight) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    color = colors.invText,
                                    strokeWidth = 2.dp,
                                )
                            } else {
                                WordPracticeTrashIcon(tint = colors.invText)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WordPracticeWordMasteryRing(
    percent: Int,
    percentLabel: String,
    contentDescription: String,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val strokeWidth = WordPracticeDimens.wordCardMasteryRingStroke
    val progress = (percent.coerceIn(0, 100) / 100f)
    val ringColor = colors.masteryRingColor(percent)
    Box(
        modifier = modifier.semantics { this.contentDescription = contentDescription },
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = strokeWidth.toPx()
            val diameter = size.minDimension - stroke
            val topLeft = androidx.compose.ui.geometry.Offset(stroke / 2f, stroke / 2f)
            val arcSize = androidx.compose.ui.geometry.Size(diameter, diameter)
            drawArc(
                color = colors.invButton,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke),
            )
            if (progress > 0f) {
                drawArc(
                    color = ringColor,
                    startAngle = -90f,
                    sweepAngle = 360f * progress,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = stroke, cap = StrokeCap.Round),
                )
            }
        }
        Text(
            text = percentLabel,
            style = WordPracticeTypography.wordCardMasteryPercent,
            maxLines = 1,
        )
    }
}

internal fun WordPracticeColorTokens.masteryRingColor(percent: Int) = when {
    percent <= 25 -> favorite
    percent < 75 -> heroButton
    else -> success
}
