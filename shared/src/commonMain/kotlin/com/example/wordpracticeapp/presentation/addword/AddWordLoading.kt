package com.example.wordpracticeapp.presentation.addword

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticePrimaryButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AddWordLoading(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val headerTop = WordPracticeDimens.addWordHeaderTop
    val scrollTopInset =
        headerTop + WordPracticeDimens.screenBackButtonTouchSize + WordPracticeSpacing.space3
    WordPracticeShimmerHost {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(colors.bg),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = horizontal)
                    .padding(top = scrollTopInset),
            ) {
                Text(
                    text = strings.addWordScreenTitle,
                    style = WordPracticeTypography.loginTitle,
                )
                AddWordLoadingLabeledField(
                    modifier = Modifier.padding(top = WordPracticeDimens.addWordFieldGap),
                )
                AddWordLoadingLabeledField(
                    modifier = Modifier.padding(top = WordPracticeDimens.addWordFieldGap),
                )
                WordPracticeShimmerBone(
                    modifier = Modifier
                        .padding(top = WordPracticeDimens.addWordCategorySectionTop)
                        .width(WordPracticeDimens.addWordLoadingLabelWidth)
                        .height(WordPracticeDimens.addWordLoadingLabelHeight),
                )
                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = WordPracticeDimens.labelFieldGap),
                    horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                    verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                ) {
                    AddWordLoadingChip(WordPracticeDimens.addWordLoadingChipWidthMedium)
                    AddWordLoadingChip(WordPracticeDimens.addWordLoadingChipWidthLong)
                    AddWordLoadingChip(WordPracticeDimens.addWordLoadingChipWidthShort)
                    AddWordLoadingChip(WordPracticeDimens.addWordLoadingChipWidthLong)
                    AddWordLoadingChip(WordPracticeDimens.addWordLoadingChipWidthMedium)
                }
                Spacer(Modifier.height(WordPracticeDimens.addWordScrollBottomInset))
            }
            WordPracticeScreenBackButton(
                contentDescription = strings.navigateBackContentDescription,
                onClick = onBackClick,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(horizontal = horizontal)
                    .padding(top = headerTop),
            )
            WordPracticePrimaryButton(
                text = strings.addWordSaveLabel,
                onClick = {},
                enabled = false,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = horizontal)
                    .padding(bottom = WordPracticeDimens.addWordFooterBottom),
            )
        }
    }
}

@Composable
private fun AddWordLoadingLabeledField(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        WordPracticeShimmerBone(
            modifier = Modifier
                .width(WordPracticeDimens.addWordLoadingLabelWidth)
                .height(WordPracticeDimens.addWordLoadingLabelHeight),
        )
        WordPracticeShimmerBone(
            modifier = Modifier
                .padding(top = WordPracticeDimens.labelFieldGap)
                .fillMaxWidth()
                .height(WordPracticeDimens.fieldHeight),
            shape = RoundedCornerShape(WordPracticeRadii.pill),
        )
    }
}

@Composable
private fun AddWordLoadingChip(width: Dp) {
    WordPracticeShimmerBone(
        modifier = Modifier
            .width(width)
            .height(WordPracticeDimens.chipHeight),
        shape = RoundedCornerShape(WordPracticeRadii.chip),
    )
}

@Preview(
    name = "Add word loading — light",
    widthDp = 390,
    heightDp = 844,
    showBackground = true,
)
@Composable
private fun AddWordLoadingPreviewLight() {
    WordPracticeTheme {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            AddWordLoading(onBackClick = {})
        }
    }
}
