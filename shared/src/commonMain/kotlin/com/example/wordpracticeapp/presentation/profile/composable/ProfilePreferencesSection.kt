package com.example.wordpracticeapp.presentation.profile.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileBellIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileLogOutIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileThemeMoonIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileThemeSunIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileThemeSystemIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSegmentedControl
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSegmentedItem
import com.example.wordpracticeapp.presentation.components.foundation.wordPracticePressScale
import com.example.wordpracticeapp.presentation.i18n.LocalUiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.root.LocalAppearanceSelection
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.profileThemePickerTrackShadow
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
internal fun ProfilePreferencesSection(
    notificationsEnabled: Boolean,
    logOutInFlight: Boolean,
    onUiLanguageSelected: (UiLanguage) -> Unit,
    onNotificationsToggled: (Boolean) -> Unit,
    onLogOutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val appearanceSelection = LocalAppearanceSelection.current
    val uiLanguage = LocalUiLanguage.current
    val themeIndex = appearanceSelection.mode.toSegmentIndex()
    val languageIndex = uiLanguage.toSegmentIndex()

    Column(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
        ) {
            CompositionLocalProvider(LocalTextStyle provides TextStyle()) {
                Text(
                    text = strings.profilePreferencesTitle,
                    style = WordPracticeTypography.profilePreferencesTitle,
                )
            }
            ProfileThemePicker(
                themeIndex = themeIndex,
                onThemeIndexSelected = { index ->
                    appearanceSelection.onSelect(appearanceModeForSegmentIndex(index))
                },
            )
            ProfileLanguagePicker(
                languageIndex = languageIndex,
                onLanguageIndexSelected = { index ->
                    onUiLanguageSelected(uiLanguageForSegmentIndex(index))
                },
            )
            ProfileNotificationsRow(
                notificationsEnabled = notificationsEnabled,
                onNotificationsToggled = onNotificationsToggled,
            )
        }
        ProfileLogOutRow(
            logOutInFlight = logOutInFlight,
            onLogOutClick = onLogOutClick,
            modifier = Modifier.padding(top = WordPracticeDimens.profilePreferencesBeforeLogOutGap),
        )
    }
}

@Composable
private fun ProfilePreferenceField(
    label: String,
    modifier: Modifier = Modifier,
    segmentedContent: @Composable () -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
    ) {
        Text(
            text = label,
            style = WordPracticeTypography.profilePreferenceLabel,
        )
        segmentedContent()
    }
}

@Composable
private fun ProfilePreferencesSegmentedControl(
    segments: List<WordPracticeSegmentedItem>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    segmentIconSlot: Dp = WordPracticeDimens.profileSegmentIconSlot,
) {
    val colors = WordPracticeTheme.colors
    WordPracticeSegmentedControl(
        modifier = modifier
            .fillMaxWidth()
            .profileThemePickerTrackShadow(),
        trackHeight = WordPracticeDimens.profileThemeSegmentedHeight,
        segmentIconSlot = segmentIconSlot,
        trackBackgroundColor = colors.surface,
        selectedSegmentLabelStyle = WordPracticeTypography.profileThemeSegmentLabelSelected,
        unselectedSegmentLabelStyle = WordPracticeTypography.profileThemeSegmentLabel,
        segments = segments,
        selectedIndex = selectedIndex,
        onSelectedIndexChange = onSelectedIndexChange,
    )
}

@Composable
private fun ProfileThemePicker(
    themeIndex: Int,
    onThemeIndexSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    ProfilePreferenceField(
        modifier = modifier,
        label = strings.profileThemeLabel,
    ) {
        ProfilePreferencesSegmentedControl(
            segmentIconSlot = WordPracticeDimens.profileThemeSegmentIconSlot,
            segments = listOf(
                WordPracticeSegmentedItem(
                    label = strings.profileThemeLightLabel,
                    leading = {
                        WordPracticeProfileThemeSunIcon(
                            tint = colors.themeSegmentIconTint(themeIndex == 0),
                        )
                    },
                ),
                WordPracticeSegmentedItem(
                    label = strings.profileThemeDarkLabel,
                    leading = {
                        WordPracticeProfileThemeMoonIcon(
                            tint = colors.themeSegmentIconTint(themeIndex == 1),
                        )
                    },
                ),
                WordPracticeSegmentedItem(
                    label = strings.profileThemeSystemLabel,
                    leading = {
                        WordPracticeProfileThemeSystemIcon(
                            tint = colors.themeSegmentIconTint(themeIndex == 2),
                        )
                    },
                ),
            ),
            selectedIndex = themeIndex,
            onSelectedIndexChange = onThemeIndexSelected,
        )
    }
}

@Composable
private fun ProfileLanguagePicker(
    languageIndex: Int,
    onLanguageIndexSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    ProfilePreferenceField(
        modifier = modifier,
        label = strings.profileAppLanguageLabel,
    ) {
        ProfilePreferencesSegmentedControl(
            segments = listOf(
                WordPracticeSegmentedItem(label = strings.profileLanguageEnglishLabel),
                WordPracticeSegmentedItem(label = strings.profileLanguageTurkishLabel),
            ),
            selectedIndex = languageIndex,
            onSelectedIndexChange = onLanguageIndexSelected,
        )
    }
}

@Composable
private fun ProfileNotificationsRow(
    notificationsEnabled: Boolean,
    onNotificationsToggled: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    ProfileOutlinedCard(
        modifier = modifier.fillMaxWidth(),
        padding = PaddingValues(
            horizontal = WordPracticeDimens.profileNotificationsCardPaddingHorizontal,
            vertical = WordPracticeDimens.profileNotificationsCardPaddingVertical,
        ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
        ) {
            Box(
                modifier = Modifier
                    .size(WordPracticeDimens.profileNotificationsIconContainer)
                    .clip(CircleShape)
                    .background(colors.primaryContainer, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                WordPracticeProfileBellIcon(tint = colors.profileNotificationsIconTint)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = strings.profileNotificationsTitle,
                    style = WordPracticeTypography.profileNotificationTitle,
                )
                Text(
                    text = strings.profileNotificationsSubtitle,
                    modifier = Modifier.padding(top = WordPracticeSpacing.space1),
                    style = WordPracticeTypography.profileNotificationSubtitle,
                )
            }
            Switch(
                checked = notificationsEnabled,
                onCheckedChange = onNotificationsToggled,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = colors.onPrimary,
                    checkedTrackColor = colors.primary,
                    uncheckedThumbColor = colors.surface,
                    uncheckedTrackColor = colors.border,
                ),
            )
        }
    }
}

@Composable
private fun ProfileLogOutRow(
    logOutInFlight: Boolean,
    onLogOutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val logOutInteraction = remember { MutableInteractionSource() }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WordPracticeDimens.touchMin)
            .wordPracticePressScale(logOutInteraction)
            .clickable(
                interactionSource = logOutInteraction,
                indication = null,
                enabled = !logOutInFlight,
                role = Role.Button,
                onClick = onLogOutClick,
            ),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        WordPracticeProfileLogOutIcon(tint = colors.favorite)
        Text(
            text = strings.profileLogOutLabel,
            modifier = Modifier.padding(start = WordPracticeSpacing.space2),
            style = WordPracticeTypography.profileLogOut,
        )
    }
}