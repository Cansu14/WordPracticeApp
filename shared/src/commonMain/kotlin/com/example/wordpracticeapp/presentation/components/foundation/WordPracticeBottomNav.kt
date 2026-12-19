package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.home.HOME_PREVIEW_WIDTH_DP
import com.example.wordpracticeapp.presentation.home.HomePreviewTheme
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.bottomNavBar
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordPracticeBottomNav(
    selectedTab: WordPracticeMainTab,
    onTabSelected: (WordPracticeMainTab) -> Unit,
    modifier: Modifier = Modifier,
    visible: Boolean = true,
) {
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter = slideInVertically(barTween()) { it } + fadeIn(barTween()),
        exit = slideOutVertically(barTween()) { it } + fadeOut(barTween()),
    ) {
        WordPracticeBottomNavContent(
            selectedTab = selectedTab,
            onTabSelected = onTabSelected,
        )
    }
}

@Composable
private fun WordPracticeBottomNavContent(
    selectedTab: WordPracticeMainTab,
    onTabSelected: (WordPracticeMainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val barShape = RoundedCornerShape(WordPracticeRadii.tabBar)
    val density = LocalDensity.current
    val navBottom = with(density) {
        val inset = WindowInsets.navigationBars.getBottom(this)
        val trim = WordPracticeDimens.homeBottomNavNavInsetTrim.roundToPx()
        (inset - trim).coerceAtLeast(0).toDp()
    }
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.bg)
            .padding(bottom = navBottom)
            .padding(
                start = WordPracticeSpacing.space4,
                end = WordPracticeSpacing.space4,
                top = WordPracticeDimens.homeBottomNavOuterPaddingTop,
                bottom = WordPracticeDimens.homeBottomNavOuterPaddingBottom,
            ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(WordPracticeDimens.tabBarHeight)
                .bottomNavBar()
                .clip(barShape)
                .background(colors.surface)
                .border(width = WordPracticeDimens.fieldBorderWidth, color = colors.border, shape = barShape)
                .padding(5.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            BottomNavItem(
                label = strings.homeNavHomeLabel,
                selected = selectedTab == WordPracticeMainTab.Home,
                onClick = { onTabSelected(WordPracticeMainTab.Home) },
                modifier = Modifier.weight(1f),
            ) { tint, selected ->
                WordPracticeTabHomeIcon(tint = tint, filled = selected)
            }
            BottomNavItem(
                label = strings.homeNavWordsLabel,
                selected = selectedTab == WordPracticeMainTab.Words,
                onClick = { onTabSelected(WordPracticeMainTab.Words) },
                modifier = Modifier.weight(1f),
            ) { tint, _ ->
                WordPracticeTabWordsIcon(tint = tint)
            }
            BottomNavItem(
                label = strings.homeNavPracticeLabel,
                selected = selectedTab == WordPracticeMainTab.Practice,
                onClick = { onTabSelected(WordPracticeMainTab.Practice) },
                modifier = Modifier.weight(1f),
            ) { tint, _ ->
                WordPracticeTabPracticeIcon(tint = tint)
            }
            BottomNavItem(
                label = strings.homeNavProfileLabel,
                selected = selectedTab == WordPracticeMainTab.Profile,
                onClick = { onTabSelected(WordPracticeMainTab.Profile) },
                modifier = Modifier.weight(1f),
            ) { tint, _ ->
                WordPracticeTabProfileIcon(tint = tint)
            }
        }
    }
}

private fun <T> barTween() = tween<T>(durationMillis = WordPracticeDimens.bottomBarAnimMillis)

@Composable
private fun BottomNavItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: @Composable (tint: androidx.compose.ui.graphics.Color, filled: Boolean) -> Unit,
) {
    val colors = WordPracticeTheme.colors
    val itemShape = RoundedCornerShape(WordPracticeRadii.pill)
    val background = if (selected) colors.primary else colors.surface
    val contentColor = if (selected) colors.onPrimary else colors.text2
    Column(
        modifier = modifier
            .height(WordPracticeDimens.homeBottomNavInnerHeight)
            .semantics { this.selected = selected }
            .clip(itemShape)
            .background(background)
            .clickable(role = Role.Tab, onClick = onClick)
            .padding(vertical = WordPracticeDimens.bottomNavItemIconLabelGap),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        icon(contentColor, selected)
        Text(
            text = label,
            style = if (selected) {
                WordPracticeTypography.bottomNavLabelActive
            } else {
                WordPracticeTypography.bottomNavLabelInactive
            },
            color = contentColor,
        )
    }
}

@Preview(
    name = "Bottom nav — light",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = 120,
    showBackground = true,
)
@Composable
private fun WordPracticeBottomNavPreviewLight() {
    HomePreviewTheme(dark = false) {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            WordPracticeBottomNav(
                selectedTab = WordPracticeMainTab.Home,
                onTabSelected = {},
            )
        }
    }
}

@Preview(
    name = "Bottom nav — dark",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = 120,
    showBackground = true,
)
@Composable
private fun WordPracticeBottomNavPreviewDark() {
    HomePreviewTheme(dark = true) {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            WordPracticeBottomNav(
                selectedTab = WordPracticeMainTab.Home,
                onTabSelected = {},
            )
        }
    }
}
