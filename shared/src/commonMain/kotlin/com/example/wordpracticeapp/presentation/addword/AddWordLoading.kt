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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButtonLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticePrimaryButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeLabeledFieldLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerChipLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerLineLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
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
                WordPracticeScreenTitleLoading(
                    width = WordPracticeDimens.addWordLoadingScreenTitleWidth,
                )
                WordPracticeLabeledFieldLoading(
                    modifier = Modifier.padding(top = WordPracticeDimens.addWordFieldGap),
                )
                WordPracticeLabeledFieldLoading(
                    modifier = Modifier.padding(top = WordPracticeDimens.addWordFieldGap),
                )
                WordPracticeShimmerLineLoading(
                    width = WordPracticeDimens.addWordLoadingLabelWidth,
                    height = WordPracticeDimens.addWordLoadingLabelHeight,
                    modifier = Modifier.padding(top = WordPracticeDimens.addWordCategorySectionTop),
                )
                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = WordPracticeDimens.labelFieldGap),
                    horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                    verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                ) {
                    WordPracticeShimmerChipLoading(WordPracticeDimens.addWordLoadingChipWidthMedium)
                    WordPracticeShimmerChipLoading(WordPracticeDimens.addWordLoadingChipWidthLong)
                    WordPracticeShimmerChipLoading(WordPracticeDimens.addWordLoadingChipWidthShort)
                    WordPracticeShimmerChipLoading(WordPracticeDimens.addWordLoadingChipWidthLong)
                    WordPracticeShimmerChipLoading(WordPracticeDimens.addWordLoadingChipWidthMedium)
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
            WordPracticeButterButtonLoading(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = horizontal)
                    .padding(bottom = WordPracticeDimens.addWordFooterBottom)
            )
        }
    }
}


