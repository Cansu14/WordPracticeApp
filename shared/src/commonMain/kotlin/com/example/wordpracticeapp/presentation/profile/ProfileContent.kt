package com.example.wordpracticeapp.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.profile.composable.ProfileHeaderRow
import com.example.wordpracticeapp.presentation.profile.composable.ProfilePreferencesSection
import com.example.wordpracticeapp.presentation.profile.composable.ProfilePracticeResultsSection
import com.example.wordpracticeapp.presentation.profile.composable.ProfileTotalWordsCard
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileReadyContent
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun ProfileContent(
    content: ProfileReadyContent,
    onUiLanguageSelected: (UiLanguage) -> Unit,
    onNotificationsToggled: (Boolean) -> Unit,
    onLogOutClick: () -> Unit,
    onBottomTabSelected: (WordPracticeMainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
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
                ProfileHeaderRow(
                    displayName = content.displayName,
                    email = content.email,
                )
                ProfileTotalWordsCard(
                    modifier = Modifier.fillMaxWidth(),
                    totalWordCount = content.totalWordCount,
                )
                ProfilePracticeResultsSection(
                    practiceCorrectCount = content.practiceCorrectCount,
                    practiceWrongCount = content.practiceWrongCount,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            ProfilePreferencesSection(
                notificationsEnabled = content.notificationsEnabled,
                logOutInFlight = content.logOutInFlight,
                onUiLanguageSelected = onUiLanguageSelected,
                onNotificationsToggled = onNotificationsToggled,
                onLogOutClick = onLogOutClick,
                modifier = Modifier.padding(top = WordPracticeDimens.profilePreferencesSectionTop),
            )
        }
        WordPracticeBottomNav(
            selectedTab = WordPracticeMainTab.Profile,
            onTabSelected = onBottomTabSelected,
        )
    }
}