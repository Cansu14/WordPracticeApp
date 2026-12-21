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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeLabeledFieldLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBottomActionLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBottomActionStyle
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScrollContentFade
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerChipLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerLineLoading
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.root.screenHeaderTop
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AddWordLoading(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val headerTop = screenHeaderTop(WordPracticeDimens.addWordHeaderTop)
    val scrollTopInset =
        headerTop + WordPracticeDimens.screenBackButtonTouchSize + WordPracticeSpacing.space3
    val listFadeHeight = WordPracticeDimens.editCategoriesListFadeHeight
    WordPracticeShimmerHost {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(colors.bg),
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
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
                        WordPracticeLabeledFieldLoading(
                            modifier = Modifier.padding(top = WordPracticeDimens.labelFieldGap),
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
                        Spacer(
                            Modifier.height(listFadeHeight + WordPracticeSpacing.space3),
                        )
                    }
                    WordPracticeScrollContentFade(
                        fadeColor = colors.bg,
                        height = listFadeHeight,
                        modifier = Modifier.align(Alignment.BottomCenter),
                    )
                }
                WordPracticeScreenBottomActionLoading(
                    style = WordPracticeScreenBottomActionStyle.Primary,
                )
            }
            WordPracticeScreenBackButton(
                contentDescription = strings.navigateBackContentDescription,
                onClick = onBackClick,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(horizontal = horizontal)
                    .padding(top = headerTop),
            )
        }
    }
}

@Preview(
    name = "Add word loading — light",
    widthDp = 390,
    heightDp = 844,
    showBackground = true,
    backgroundColor = 0xFFFFF7F2,
)
@Composable
private fun AddWordLoadingPreviewLight() {
    WordPracticeTheme {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            AddWordLoading(onBackClick = {})
        }
    }
}
