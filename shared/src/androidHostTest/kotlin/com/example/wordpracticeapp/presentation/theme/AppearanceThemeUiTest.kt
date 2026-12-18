package com.example.wordpracticeapp.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import kotlin.test.assertEquals

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = RobolectricDeviceQualifiers.Pixel7)
class AppearanceThemeUiTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Composable
    private fun CaptureTokens(onColors: (WordPracticeColorTokens) -> Unit) {
        onColors(WordPracticeTheme.colors)
    }

    private fun tokensFor(appearance: AppearanceMode): WordPracticeColorTokens {
        var captured: WordPracticeColorTokens? = null
        composeRule.setContent {
            WordPracticeTheme(appearance = appearance) {
                CaptureTokens { captured = it }
            }
        }
        composeRule.waitForIdle()
        return checkNotNull(captured)
    }

    @Test
    fun lightUsesLightTokens() {
        assertEquals(WordPracticeColors.light, tokensFor(AppearanceMode.Light))
    }

    @Test
    fun darkUsesDarkTokens() {
        assertEquals(WordPracticeColors.dark, tokensFor(AppearanceMode.Dark))
    }

    @Test
    fun systemFollowsTheDevice() {
        // Robolectric defaults to a light device.
        assertEquals(WordPracticeColors.light, tokensFor(AppearanceMode.System))
    }

    @Test
    fun switchingAppearanceRecomposesWithTheNewTokens() {
        var appearance by mutableStateOf(AppearanceMode.Light)
        var bg = Color.Unspecified
        composeRule.setContent {
            WordPracticeTheme(appearance = appearance) {
                CaptureTokens { bg = it.bg }
            }
        }
        composeRule.waitForIdle()
        assertEquals(WordPracticeColors.light.bg, bg)

        appearance = AppearanceMode.Dark
        composeRule.waitForIdle()
        assertEquals(WordPracticeColors.dark.bg, bg)
    }
}
