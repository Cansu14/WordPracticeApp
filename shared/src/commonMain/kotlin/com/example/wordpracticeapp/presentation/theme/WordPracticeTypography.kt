package com.example.wordpracticeapp.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

private fun TextStyle.uiTrimmed(trim: LineHeightStyle.Trim = LineHeightStyle.Trim.Both): TextStyle = copy(
    lineHeightStyle = LineHeightStyle(
        alignment = LineHeightStyle.Alignment.Center,
        trim = trim,
    ),
).withUiTrimPlatformStyle()

object WordPracticeTypography {
    @Composable
    fun materialTypography(colors: WordPracticeColorTokens): Typography {
        val fredoka = WordPracticeFontFamily.fredoka
        val nunito = WordPracticeFontFamily.nunito
        val nunitoExtraBold = WordPracticeFontFamily.nunitoExtraBold
        val wordHero = TextStyle(
            fontFamily = fredoka,
            fontWeight = FontWeight.SemiBold,
            fontSize = 38.sp,
            lineHeight = 44.sp,
            letterSpacing = (-0.01).em,
            color = colors.text1,
        )
        val titleScreen = TextStyle(
            fontFamily = fredoka,
            fontWeight = FontWeight.SemiBold,
            fontSize = 30.sp,
            lineHeight = 36.sp,
            letterSpacing = (-0.01).em,
            color = colors.text1,
        ).uiTrimmed()
        val wordCard = TextStyle(
            fontFamily = fredoka,
            fontWeight = FontWeight.SemiBold,
            fontSize = 24.sp,
            lineHeight = 28.sp,
            letterSpacing = (-0.01).em,
            color = colors.text1,
        )
        return Typography(
            displayLarge = wordHero,
            headlineLarge = titleScreen,
            headlineMedium = wordCard,
            titleLarge = TextStyle(
                fontFamily = nunitoExtraBold,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp,
                lineHeight = 24.sp,
                color = colors.text1,
            ),
            titleMedium = TextStyle(
                fontFamily = nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = colors.text1,
            ).uiTrimmed(),
            bodyLarge = TextStyle(
                fontFamily = nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = colors.text1,
            ).uiTrimmed(),
            bodyMedium = TextStyle(
                fontFamily = nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = colors.text2,
            ).uiTrimmed(),
            labelLarge = TextStyle(
                fontFamily = nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                lineHeight = 20.sp,
                color = colors.text1,
            ),
            labelMedium = TextStyle(
                fontFamily = nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                color = colors.text1,
            ),
            labelSmall = TextStyle(
                fontFamily = nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.1.em,
                color = colors.text2,
            ),
        )
    }

    val fieldLabel: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunito,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 13.sp,
            lineHeight = 18.sp,
        ).uiTrimmed()

    val buttonPrimary: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunito,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            lineHeight = 22.sp,
        ).uiTrimmed()

    val buttonButter: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunito,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp,
            lineHeight = 22.sp,
        ).uiTrimmed()

    /** WOTD hero CTA — Nunito 15/22, extra bold (no +/- icon). */
    val homeWotdCtaLabel: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = colors.onHeroButton,
            ).uiTrimmed()
        }

    val fieldHint: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    val fieldInput: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunito,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            lineHeight = 22.sp,
        ).uiTrimmed()

    /** Login title — Fredoka, `--t1`. */
    val loginTitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 30.sp,
                lineHeight = 36.sp,
                letterSpacing = (-0.01).em,
                color = colors.text1,
            ).uiTrimmed()
        }

    /** Login screen — matches `Login.dc.html` (15/22, weight 600, `--t2`). */
    val loginSubtitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    /** Login footer prompt — 15/22, weight 600. */
    val loginFooterPrompt: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = colors.text2,
            ).uiTrimmed(trim = LineHeightStyle.Trim.None)
        }

    /** Login footer link — 15/22, weight 800. */
    val loginFooterLink: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = colors.primary,
            ).uiTrimmed(trim = LineHeightStyle.Trim.None)
        }

    val homeWotdEyebrow: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.12.em,
                color = colors.heroText,
            ).uiTrimmed()
        }

    val homeWotdTerm: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 38.sp,
                lineHeight = 44.sp,
                letterSpacing = (-0.01).em,
                color = colors.heroText,
            ).uiTrimmed()
        }

    val homeWotdTranslation: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                color = colors.heroText,
            ).uiTrimmed()
        }

    val homeErrorTitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 26.sp,
                lineHeight = 32.sp,
                letterSpacing = (-0.01).em,
                color = colors.text1,
            ).uiTrimmed()
        }

    val homeErrorMessage: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    val homeSectionTitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 24.sp,
                lineHeight = 30.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    val homePracticeTitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 22.sp,
                lineHeight = 28.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    val practiceHeroSessionTitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 28.sp,
                lineHeight = 34.sp,
                letterSpacing = (-0.01).em,
                color = colors.heroText,
            ).uiTrimmed()
        }

    val practiceHeroFilterLabel: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = colors.heroText,
            ).uiTrimmed()
        }

    val homePracticeRingCount: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 30.sp,
                lineHeight = 32.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    val homePracticeRingCaption: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                lineHeight = 14.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    val wordCardTerm: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 26.sp,
                lineHeight = 32.sp,
                color = colors.invText,
            ).uiTrimmed()
        }

    val wordCardTranslation: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = colors.invSub,
            ).uiTrimmed()
        }

    val wordCardNote: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Medium,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                color = colors.invSub.copy(alpha = WordPracticeOpacities.wordCardNote),
            ).uiTrimmed()
        }

    val wordsScreenTitle: TextStyle
        @Composable get() = loginTitle

    val wordsSearchQuery: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                lineHeight = 22.sp,
                letterSpacing = (-0.01).em,
                color = colors.text1,
            ).uiTrimmed()
        }

    val wordsNoResultsTitle: TextStyle
        @Composable get() = homeErrorTitle

    val wordsNoResultsMessage: TextStyle
        @Composable get() = homeErrorMessage

    val editCategoriesRowName: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                lineHeight = 22.sp,
                letterSpacing = (-0.01).em,
                color = colors.text1,
            ).uiTrimmed()
        }

    val editCategoriesAddCategoryLabel: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            val shadowAlpha = if (colors.isDark) 0.45f else 0.32f
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Black,
                fontSize = 16.sp,
                lineHeight = 22.sp,
                color = colors.onHeroButton,
                shadow = Shadow(
                    color = colors.text1.copy(alpha = shadowAlpha),
                    offset = Offset(0f, 2f),
                    blurRadius = 3f,
                ),
            ).uiTrimmed()
        }

    val editCategoriesRowWordCount: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    val wordsCountBadge: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 13.sp,
                lineHeight = 16.sp,
                color = colors.onPrimaryContainer,
            ).uiTrimmed()
        }

    val wordCardCategory: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                color = colors.invText,
            ).uiTrimmed()
        }

    val wordCardMasteryPercent: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 10.sp,
                lineHeight = 12.sp,
                color = colors.invText,
            ).uiTrimmed()
        }

    val bottomNavLabelActive: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                lineHeight = 14.sp,
                color = colors.onPrimary,
            ).uiTrimmed()
        }

    val bottomNavLabelInactive: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 11.sp,
                lineHeight = 14.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    /** Profile header name — Fredoka (design). */
    val profileDisplayName: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 28.sp,
                lineHeight = 34.sp,
                letterSpacing = (-0.01).em,
                color = colors.text1,
            ).uiTrimmed()
        }

    /** Profile email — Nunito 14/20. */
    val profileEmail: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    /** Profile stat label (e.g. Total words). */
    val profileStatLabel: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    /** Profile stat value — Fredoka (matches word-card hero scale on profile). */
    val profileStatValue: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 28.sp,
                lineHeight = 32.sp,
                letterSpacing = (-0.01).em,
                color = colors.text1,
            ).uiTrimmed(trim = LineHeightStyle.Trim.LastLineBottom)
        }

    /** Profile “Preferences” heading. */
    val profilePreferencesTitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunitoExtraBold,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 20.sp,
                lineHeight = 26.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    /** Practice results card — section title. */
    val profilePracticeResultsTitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunitoExtraBold,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp,
                lineHeight = 23.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    /** Practice results card — “%N correct” (primary / mor). */
    val profilePracticePercent: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = colors.primary,
            ).uiTrimmed()
        }

    /** Practice results — bold count (e.g. 312). */
    val profilePracticeStatCount: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.sp,
                lineHeight = 21.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    /** Practice results — suffix (Correct / Wrong); matches [profilePracticeStatCount]. */
    val profilePracticeStatSuffix: TextStyle
        @Composable get() = profilePracticeStatCount

    /** Theme / language field labels on profile. */
    val profilePreferenceLabel: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    /** Segmented control segment label on profile. */
    val profileSegmentLabel: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunito,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            lineHeight = 18.sp,
        ).uiTrimmed()

    /** Filter cards — language direction segment (unselected). */
    val filterCardsLanguageDirectionSegmentLabel: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunito,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            lineHeight = 20.sp,
        ).uiTrimmed()

    /** Filter cards — language direction segment (selected on primary fill). */
    val filterCardsLanguageDirectionSegmentLabelSelected: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunitoExtraBold,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            lineHeight = 20.sp,
        ).uiTrimmed()

    /** Theme picker — unselected segment (Light / Dark / System). */
    val profileThemeSegmentLabel: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunito,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            lineHeight = 18.sp,
        ).uiTrimmed()

    /** Theme picker — selected segment (icon + label). */
    val profileThemeSegmentLabelSelected: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunitoExtraBold,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            lineHeight = 18.sp,
        ).uiTrimmed()

    /** Notifications row title. */
    val profileNotificationTitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    /** Notifications row subtitle on profile. */
    val profileNotificationSubtitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    /** Log out action label. */
    val profileLogOut: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = colors.favorite,
            ).uiTrimmed()
        }

    val setCategorySheetTitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 24.sp,
                lineHeight = 30.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    val setCategoryErrorBody: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    val sheetLoadErrorTitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                lineHeight = 22.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    val sheetLoadErrorMessage: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    val actionErrorBannerTitle: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                lineHeight = 20.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    val actionErrorBannerMessage: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                lineHeight = 17.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    val actionErrorBannerIconMark: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                lineHeight = 20.sp,
                color = colors.heroText,
            ).uiTrimmed()
        }

    val categoryChipSelected: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunito,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            lineHeight = 20.sp,
        ).uiTrimmed()

    /** Filter cards — selected card-count chip. */
    val filterCardsCountChipSelected: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunitoExtraBold,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            lineHeight = 20.sp,
        ).uiTrimmed()

    val categoryChipDefault: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunito,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            lineHeight = 20.sp,
        ).uiTrimmed()

    val addCategoryChipLabel: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunito,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            lineHeight = 20.sp,
        ).uiTrimmed()

    /** Set category sheet — Cancel (Nunito 15/22, bold, `--t2`). */
    val setCategoryCancelLabel: TextStyle
        @Composable get() = TextStyle(
            fontFamily = WordPracticeFontFamily.nunito,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            lineHeight = 22.sp,
        ).uiTrimmed()

    /** Practice complete hero — correct count (e.g. 15). */
    val practiceResultScoreCorrect: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 32.sp,
                lineHeight = 38.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    /** Practice complete hero — muted total suffix (e.g. /26). */
    val practiceResultScoreTotal: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp,
                lineHeight = 24.sp,
                color = colors.text2,
            ).uiTrimmed()
        }

    /** Practice complete percent inside the ring (e.g. 58%). */
    val practiceResultPercentRing: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 24.sp,
                lineHeight = 30.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    /** Practice complete stat row label (Correct / Wrong / Not answered). */
    val practiceResultStatLabel: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.nunito,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

    /** Practice complete stat row count. */
    val practiceResultStatCount: TextStyle
        @Composable get() {
            val colors = WordPracticeTheme.colors
            return TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 24.sp,
                lineHeight = 30.sp,
                color = colors.text1,
            ).uiTrimmed()
        }

}