package com.example.wordpracticeapp.presentation.editcategories

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCircleIconButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeTrashIcon
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.editCategoriesWordCountLabel
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.editCategoriesCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
internal fun EditCategoriesCategoryCard(
    name: String,
    wordCount: Int,
    deleteContentDescription: String,
    deleteEnabled: Boolean,
    deleteInFlight: Boolean,
    onCategoryClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.editCategoriesCard)
    val cardInteraction = remember { MutableInteractionSource() }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = WordPracticeSpacing.space1)
            .heightIn(min = WordPracticeDimens.editCategoriesCardMinHeight)
            .editCategoriesCard()
            .background(colors.surface, shape)
            .border(
                width = WordPracticeDimens.fieldBorderWidth,
                color = colors.border,
                shape = shape,
            )
            .clickable(
                interactionSource = cardInteraction,
                indication = null,
                enabled = !deleteInFlight,
                role = Role.Button,
                onClick = onCategoryClick,
            )
            .padding(
                start = WordPracticeSpacing.space5,
                end = WordPracticeSpacing.space3,
                top = WordPracticeSpacing.space3,
                bottom = WordPracticeSpacing.space3,
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = name,
                style = WordPracticeTypography.editCategoriesRowName,
            )
            Text(
                text = strings.editCategoriesWordCountLabel(wordCount),
                modifier = Modifier.padding(top = 2.dp),
                style = WordPracticeTypography.editCategoriesRowWordCount,
            )
        }
        WordPracticeCircleIconButton(
            contentDescription = deleteContentDescription,
            onClick = onDeleteClick,
            enabled = deleteEnabled && !deleteInFlight,
            containerColor = colors.primaryContainer,
            circleSize = WordPracticeDimens.editCategoriesRowDeleteButtonSize,
        ) {
            if (deleteInFlight) {
                CircularProgressIndicator(
                    modifier = Modifier.size(WordPracticeDimens.editCategoriesRowDeleteIconSize),
                    color = colors.onPrimaryContainer,
                    strokeWidth = WordPracticeDimens.fieldBorderWidth,
                )
            } else {
                WordPracticeTrashIcon(
                    tint = colors.onPrimaryContainer,
                    modifier = Modifier.size(WordPracticeDimens.editCategoriesRowDeleteIconSize),
                )
            }
        }
    }
}