package com.example.wordpracticeapp.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCenteredShimmerLineLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileHeaderRowLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileNotificationsRowLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfilePracticeResultsCardLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileTotalWordsCardLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSegmentedPreferenceLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerLineLoading
import com.example.wordpracticeapp.presentation.profile.composable.ProfilePreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun ProfileLoading(
    onBottomTabSelected: (WordPracticeMainTab) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    WordPracticeShimmerHost {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(colors.bg),
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = WordPracticeDimens.screenHorizontal)
                    .padding(
                        top = WordPracticeDimens.profileHeaderTop,
                        bottom = WordPracticeDimens.profileScrollBottom,
                    ),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
                ) {
                    WordPracticeProfileHeaderRowLoading()
                    WordPracticeProfileTotalWordsCardLoading()
                    WordPracticeProfilePracticeResultsCardLoading()
                }
                Column(
                    modifier = Modifier.padding(top = WordPracticeDimens.profilePreferencesSectionTop),
                    verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
                ) {
                    WordPracticeShimmerLineLoading(
                        width = WordPracticeDimens.profileLoadingPreferencesTitleWidth,
                        height = WordPracticeDimens.homeLoadingBoneHeightMd,
                    )
                    WordPracticeSegmentedPreferenceLoading()
                    WordPracticeSegmentedPreferenceLoading()
                    WordPracticeProfileNotificationsRowLoading()
                    Spacer(modifier = Modifier.height(WordPracticeDimens.profilePreferencesBeforeLogOutGap))
                    WordPracticeCenteredShimmerLineLoading(
                        width = WordPracticeDimens.profileLoadingLogOutLabelWidth,
                        height = WordPracticeDimens.homeLoadingBoneHeightMd,
                    )
                }
            }
            WordPracticeBottomNav(
                selectedTab = WordPracticeMainTab.Profile,
                onTabSelected = onBottomTabSelected,
            )
        }
    }
}

@Preview(
    name = "Profile loading — light",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = WordPracticePreview.PHONE_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_LIGHT,
)
@Composable
internal fun ProfileLoadingPreviewLight() {
    ProfilePreviewTheme(dark = false) {
        ProfileLoading()
    }
}

@Preview(
    name = "Profile loading — dark",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = WordPracticePreview.PHONE_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_DARK,
)
@Composable
internal fun ProfileLoadingPreviewDark() {
    ProfilePreviewTheme(dark = true) {
        ProfileLoading()
    }
}