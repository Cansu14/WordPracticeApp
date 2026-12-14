package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.editCategoriesCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeEditCategoryRowLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.editCategoriesCard)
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
            .padding(
                start = WordPracticeSpacing.space5,
                end = WordPracticeSpacing.space3,
                top = WordPracticeSpacing.space3,
                bottom = WordPracticeSpacing.space3,
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
        ) {
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.editCategoriesLoadingNameWidth)
                    .height(WordPracticeDimens.editCategoriesLoadingNameHeight),
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.editCategoriesLoadingCountWidth)
                    .height(WordPracticeDimens.editCategoriesLoadingCountHeight),
            )
        }
        WordPracticeShimmerBone(
            modifier = Modifier.size(WordPracticeDimens.editCategoriesRowDeleteButtonSize),
            shape = CircleShape,
        )
    }
}