package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.chipIconButton
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.wordCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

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
    showDelete: Boolean = true,
    onCardClick: (() -> Unit)? = null,
    cardClickEnabled: Boolean = true,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.wordCard)
    val cardInteractionSource = remember { MutableInteractionSource() }
    val cardContentMinHeight =
        WordPracticeDimens.homeWordCardMinHeight - WordPracticeSpacing.space4 * 2
    val interactiveCard = onCardClick != null && cardClickEnabled
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WordPracticeDimens.homeWordCardMinHeight)
            .wordCard()
            .clip(shape)
            .background(colors.invBg)
            .wordPracticePressScale(cardInteractionSource)
            .then(
                if (interactiveCard) {
                    Modifier.clickable(
                        interactionSource = cardInteractionSource,
                        indication = null,
                        enabled = cardClickEnabled,
                        role = Role.Button,
                        onClick = onCardClick,
                    )
                } else {
                    Modifier
                },
            ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = WordPracticeSpacing.space5,
                    end = WordPracticeSpacing.space4,
                    top = WordPracticeSpacing.space4,
                    bottom = WordPracticeSpacing.space4,
                ),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
            verticalAlignment = Alignment.Top,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
            ) {
                Text(
                    text = term,
                    style = WordPracticeTypography.wordCardTerm,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = translation,
                    modifier = Modifier.padding(top = 2.dp),
                    style = WordPracticeTypography.wordCardTranslation,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier.height(cardContentMinHeight),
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
                if (showDelete) {
                    Spacer(modifier = Modifier.weight(1f))
                    Box(
                        modifier = Modifier
                            .size(WordPracticeDimens.touchMin)
                            .semantics { this.contentDescription = deleteContentDescription }
                            .clickable(
                                enabled = deleteEnabled,
                                role = Role.Button,
                                onClick = onDeleteClick,
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .chipIconButton()
                                .clip(RoundedCornerShape(17.dp))
                                .background(colors.invButton),
                            contentAlignment = Alignment.Center,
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