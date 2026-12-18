package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.testing.WordPracticeUiTest
import org.junit.Test
import kotlin.test.assertEquals

class BottomNavUiTest : WordPracticeUiTest() {
    private val strings = uiStrings(UiLanguage.English)

    @Test
    fun showsMainTabLabelsWhenVisible() {
        setWordPracticeContent {
            WordPracticeBottomNav(
                selectedTab = WordPracticeMainTab.Home,
                visible = true,
                onTabSelected = {},
            )
        }

        composeRule.onNodeWithText(strings.homeNavHomeLabel).assertIsDisplayed()
        composeRule.onNodeWithText(strings.homeNavWordsLabel).assertIsDisplayed()
        composeRule.onNodeWithText(strings.homeNavPracticeLabel).assertIsDisplayed()
        composeRule.onNodeWithText(strings.homeNavProfileLabel).assertIsDisplayed()
    }

    @Test
    fun hidesLabelsWhenNotVisible() {
        setWordPracticeContent {
            WordPracticeBottomNav(
                selectedTab = WordPracticeMainTab.Home,
                visible = false,
                onTabSelected = {},
            )
        }

        composeRule.onNodeWithText(strings.homeNavHomeLabel).assertIsNotDisplayed()
    }

    @Test
    fun tabClickReportsSelection() {
        var selected: WordPracticeMainTab? = null
        setWordPracticeContent {
            WordPracticeBottomNav(
                selectedTab = WordPracticeMainTab.Home,
                visible = true,
                onTabSelected = { selected = it },
            )
        }

        composeRule.onNodeWithText(strings.homeNavPracticeLabel).performClick()
        composeRule.waitForIdle()
        assertEquals(WordPracticeMainTab.Practice, selected)
    }
}
