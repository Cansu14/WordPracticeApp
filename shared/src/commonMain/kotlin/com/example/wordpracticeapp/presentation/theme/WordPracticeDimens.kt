package com.example.wordpracticeapp.presentation.theme

import androidx.compose.ui.unit.dp

object WordPracticeSpacing {
    val space1 = 4.dp
    val space2 = 8.dp
    val space3 = 12.dp
    val space4 = 16.dp
    val space5 = 20.dp
    val space6 = 24.dp
    val space8 = 32.dp
    val space10 = 40.dp
}

object WordPracticeRadii {
    val sm = 6.dp
    val md = 14.dp
    val lg = 24.dp
    val xl = 28.dp
    val wordCard = 32.dp
    val editCategoriesCard = 36.dp
    val pill = 26.dp
    val tabBar = 32.dp
    val chip = 18.dp
}

object WordPracticeDimens {
    val screenHorizontal = WordPracticeSpacing.space5
    val wordCardHorizontalInset = screenHorizontal
    val touchMin = 44.dp
    val fieldHeight = 52.dp
    val fieldTextAreaHeight = 88.dp
    val primaryButtonHeight = 52.dp
    val butterButtonHeight = 56.dp
    val chipHeight = 36.dp
    val searchHeight = 52.dp
    val tabBarHeight = 64.dp
    /** Bottom bar show/hide animation (TourGuide-aligned). */
    const val bottomBarAnimMillis = 220
    val fabSize = 56.dp
    val fieldBorderWidth = 1.5.dp

    val addCategoryChipBorderWidth = 2.dp
    val addCategoryLoadingTitleWidth = 128.dp
    val addCategoryLoadingCancelLabelWidth = 56.dp
    val focusRingWidth = 3.dp
    val fieldHorizontalPadding = 18.dp
    val labelFieldGap = WordPracticeSpacing.space2
    val loginFooterBottom = 34.dp
    val loginBrandLogoSize = 56.dp
    /** Lift centered auth content slightly above true vertical center. */
    val loginContentCenterLift = 48.dp
    /** Gap above login/register title (below brand mark). */
    val loginBrandMarkBottom = 56.dp
    val loginTitleSubtitleGap = 4.dp
    val loginFormTop = WordPracticeSpacing.space5
    val loginSubmitTop = 8.dp
    val registerSubmitTop = 12.dp
    val registerFieldHintTop = 6.dp
    val registerFieldHintStart = 18.dp
    val loginFooterPromptLinkGap = 6.dp
    val loginEyeIconEndInset = 6.dp
    val homeHeaderTop = 24.dp
    /** Trims the status-bar inset applied to every screen. */
    val screenTopInsetTrim = 16.dp
    val homeSectionGap = 20.dp
    val homeWotdHeroPadding = 20.dp
    val homePracticeRingSize = 92.dp
    val homePracticeRingStroke = 14.dp
    val homePracticeCardPadding = 18.dp
    val homeWordCardMinHeight = 96.dp
    val wordCardVerticalPadding = WordPracticeSpacing.space3
    /** Slightly tighter under the delete control than the top inset. */
    val wordCardBottomPadding = WordPracticeSpacing.space2
    val wordCardDeleteTouchSize = 40.dp
    val wordCardMasteryRingStroke = 3.dp
    val homeLoadingWotdMinHeight = 196.dp
    val homeLoadingBoneHeightSm = 12.dp
    val homeLoadingBoneHeightMd = 18.dp
    val homeLoadingBoneHeightLg = 22.dp
    val homeLoadingWotdEyebrowWidth = 96.dp
    val homeLoadingWotdTermWidth = 148.dp
    val homeLoadingWotdTranslationWidth = 168.dp
    val homeLoadingPracticeTitleWidth = 132.dp
    val homeLoadingPracticeSubtitleWidth = 160.dp
    val homeLoadingSectionTitleWidth = 120.dp
    val homeLoadingHeadlineWidth = 252.dp
    val homeLoadingHeadlineHeight = 26.dp
    val homeLoadingRecentlyAddedTitleToCardsGap = 2.dp
    val wordCardLoadingTermWidth = 100.dp
    val wordCardLoadingTranslationWidth = 120.dp
    val wordCardLoadingCategoryChipWidth = 72.dp
    val wordCardLoadingCategoryChipHeight = 24.dp
    val homeLoadingBoneRadius = 8.dp
    val homeErrorIllustrationSize = 168.dp
    val homeErrorHeroIconSize = 56.dp
    val homeErrorAccentDotLarge = 18.dp
    val homeErrorAccentDotSmall = 14.dp
    val homeErrorIllustrationToTitleGap = WordPracticeSpacing.space5
    val homeErrorTitleToMessageGap = WordPracticeSpacing.space2
    val homeErrorMessageMaxWidth = 280.dp
    val homeBottomNavOuterPaddingTop = 8.dp
    val homeBottomNavOuterPaddingBottom = 0.dp
    /** Pulls the tab bar closer to the home indicator than the full system inset. */
    val homeBottomNavNavInsetTrim = 18.dp
    val homeBottomNavInnerHeight = 52.dp
    val editCategoriesListFadeHeight = 40.dp
    val screenBottomActionBottom = 8.dp
    val bottomNavItemIconLabelGap = 2.dp
    val loginIconSize = 22.dp
    val loginIconGap = 10.dp
    val loginFieldTrailingPaddingEnd = 6.dp
    /** Set category bottom sheet — max height; shorter lists wrap to content. */
    val setCategorySheetHeight = 320.dp
    val setCategorySheetBottomPadding = WordPracticeSpacing.space2
    val setCategoryChipsMaxHeight = 112.dp
    val setCategoryChipsFadeHeight = 28.dp
    val setCategoryLoadingChipWidthShort = 64.dp
    val setCategoryLoadingChipWidthMedium = 96.dp
    val setCategoryLoadingChipWidthLong = 120.dp
    val setCategoryLoadingCancelLabelWidth = 56.dp
    val setCategoryLoadingTitleWidth = 128.dp
    val editWordSheetMaxHeight = 440.dp
    val editWordSheetBottomPadding = WordPracticeSpacing.space1
    val editWordNotesBottomGap = WordPracticeSpacing.space5
    val editWordSaveTopGap = WordPracticeSpacing.space2
    val editWordCancelHeight = 32.dp
    val editWordLoadingTitleWidth = 140.dp
    val editWordLoadingSectionLabelWidth = 88.dp
    val wordsLoadingScreenTitleWidth = 72.dp
    val addWordLoadingScreenTitleWidth = 128.dp
    val editCategoriesLoadingTitleWidth = 168.dp
    val editCategoriesLoadingSubtitleWidth = 240.dp
    val sheetLoadErrorIconCircle = 40.dp
    val sheetLoadErrorIconSize = 20.dp
    val sheetLoadErrorCardPaddingHorizontal = WordPracticeSpacing.space4
    val sheetLoadErrorCardPaddingVertical = WordPracticeSpacing.space3
    val actionErrorBannerBorderWidth = 1.5.dp
    val actionErrorBannerPaddingHorizontal = WordPracticeSpacing.space3
    val actionErrorBannerPaddingVertical = WordPracticeSpacing.space3
    val actionErrorBannerIconCircle = 36.dp
    val actionErrorBannerBottomGap = WordPracticeSpacing.space3
    val actionErrorBannerHorizontalInset = WordPracticeSpacing.space4
    val wordsHeaderTop = homeHeaderTop
    val wordsListBottomPadding = 72.dp
    val wordsNoResultsTopPadding = 40.dp
    val wordsFabBottomInset = 20.dp
    val wordsFabWithActionErrorBottomInset = 88.dp
    val wordsSearchIconSize = 24.dp
    val wordsNoResultsSearchIconSize = 52.dp
    val wordsNoResultsMinusBadgeSize = 28.dp
    val wordsNoResultsMinusIconSize = 16.dp
    val wordsCountBadgeHeight = 28.dp
    val wordsCategorySettingsButtonSize = 36.dp
    val wordsCategorySettingsIconSize = 20.dp
    val searchFieldLoadingIconSize = 22.dp
    val searchFieldLoadingTextWidth = 120.dp
    val searchFieldLoadingTextHeight = 14.dp
    val searchFieldLoadingRadius = WordPracticeRadii.lg
    val wordsLoadingChipWidthShort = 56.dp
    val wordsLoadingChipWidthMedium = 88.dp
    val wordsLoadingChipWidthLong = 104.dp
    val wordsLoadingCardCount = 3
    /** Default diameter for [WordPracticeCircleIconButton] fill. */
    val circleIconButtonSize = 36.dp
    val wordCardDeleteCircleSize = 34.dp
    val wordCardMasteryRingSize = wordCardDeleteCircleSize
    /** Stack header back — enlarged touch target and circle. */
    val screenBackButtonTouchSize = 52.dp
    val screenBackButtonSize = 44.dp
    val screenBackIconSize = 24.dp
    val editCategoriesHeaderTop = homeHeaderTop
    val editCategoriesCardMinHeight = 68.dp
    val editCategoriesRowDeleteButtonSize = 38.dp
    val editCategoriesRowDeleteIconSize = 20.dp
    val editCategoriesFooterBottom = screenBottomActionBottom
    val editCategoriesLoadingCardCount = 5
    val editCategoriesLoadingNameWidth = 112.dp
    val editCategoriesLoadingNameHeight = 16.dp
    val editCategoriesLoadingCountWidth = 72.dp
    val editCategoriesLoadingCountHeight = 12.dp
    val addWordHeaderTop = editCategoriesHeaderTop
    val addWordFooterBottom = screenBottomActionBottom
    val addWordScrollBottomInset =
        primaryButtonHeight + addWordFooterBottom + 12.dp
    val addWordFieldGap = WordPracticeSpacing.space4
    val addWordCategorySectionTop = WordPracticeSpacing.space5
    val addWordLoadingLabelWidth = 72.dp
    val addWordLoadingLabelHeight = 12.dp
    val addWordLoadingChipWidthShort = 64.dp
    val addWordLoadingChipWidthMedium = 88.dp
    val addWordLoadingChipWidthLong = 112.dp
    val profileHeaderTop = homeHeaderTop
    val profileAvatarSize = 72.dp
    val profileAvatarIconSize = 34.dp
    val profileEditNameTouchSize = 48.dp
    val profileEditNameCircleSize = 28.dp
    val profileEditNameIconSize = 15.dp
    val profileStatIconContainer = 44.dp
    val profileTotalWordsIconSize = 24.dp
    /** Matches home practice goal card inset (`homePracticeCardPadding`). */
    val profileTotalWordsCardPadding = homePracticeCardPadding
    val profileTotalWordsContentGap = homePracticeCardPadding
    val profileTotalWordsLabelToValueGap = 2.dp
    val profileTotalWordsDecorationSize = 120.dp
    /** Matches home practice goal card orb offset (`HomePracticeSummaryCard`). */
    val profileTotalWordsDecorationOffsetX = 30.dp
    val profileTotalWordsDecorationOffsetY = (-34).dp
    val profileSegmentedHeight = touchMin
    val profileSegmentIconSlot = 16.dp
    val profileThemeSegmentedHeight = 52.dp
    val profileThemeSegmentIconSlot = 18.dp
    val profileNotificationsIconContainer = 40.dp
    val profileNotificationsIconSize = 20.dp
    val profileNotificationsCardPaddingHorizontal = WordPracticeSpacing.space4
    val profileNotificationsCardPaddingVertical = WordPracticeSpacing.space3
    val profilePreferencesSectionTop = WordPracticeSpacing.space3
    val profilePreferencesBeforeLogOutGap = WordPracticeSpacing.space2
    val profilePracticeBarHeight = 14.dp
    val profilePracticeBarSegmentGap = 2.dp
    val profilePracticeStatIconSize = 16.dp
    /** Lifts check/cross icons to align with stat label cap height (trimmed Nunito line box). */
    val profilePracticeStatIconOffsetY = (-2).dp
    val profilePracticeTitleToBarGap = WordPracticeSpacing.space2
    val profileScrollBottom = WordPracticeSpacing.space4
    val profileLoadingDisplayNameWidth = 148.dp
    val profileLoadingEmailWidth = 196.dp
    val profileLoadingTotalWordsMinHeight = 92.dp
    val profileLoadingPreferencesTitleWidth = 104.dp
    val profileLoadingPreferenceLabelWidth = 80.dp
    val profileLoadingSwitchWidth = 52.dp
    val profileLoadingSwitchHeight = 32.dp
    val profileLoadingPracticeStatLineWidth = 56.dp
    val profileLoadingLogOutLabelWidth = 72.dp
    val profileCardPadding = WordPracticeSpacing.space5
    val confirmDialogPadding = WordPracticeSpacing.space5
    val profileLogOutDialogHorizontalMargin = WordPracticeSpacing.space3
    val profileLogOutDialogPadding = WordPracticeSpacing.space5
    val profileLogOutDialogIconCircleSize = profileStatIconContainer
    val profileLogOutDialogIconToTitleGap = WordPracticeSpacing.space4
    val profileLogOutIconSize = 20.dp
    val practiceSubtitleToChooseCategoryGap = WordPracticeSpacing.space8
    val practiceHeroCardMinHeight = 372.dp
    val practiceHeroCardPadding = homeWotdHeroPadding
    val practiceHeroDecorationLarge = 156.dp
    val practiceHeroDecorationSmall = 48.dp
    val practiceHeroDecorationTopStart = 108.dp
    val practiceHeroDecorationMidEnd = 72.dp
    val practiceHeroToStartPracticeGap = WordPracticeSpacing.space8
    val practiceHeroIllustrationWidth = 176.dp
    val practiceHeroIllustrationHeight = 148.dp
    val practiceHeroStackCardRadius = WordPracticeRadii.lg
    val practiceHeroFrontCardWidth = 128.dp
    val practiceHeroFrontCardHeight = 100.dp
    val practiceHeroMiddleCardWidth = 116.dp
    val practiceHeroMiddleCardHeight = 90.dp
    val practiceHeroBackCardWidth = 108.dp
    val practiceHeroBackCardHeight = 84.dp
    val practiceHeroFrontCardOffsetX = (-10).dp
    val practiceHeroFrontCardOffsetY = (-4).dp
    val practiceHeroMiddleCardOffsetX = 20.dp
    val practiceHeroMiddleCardOffsetY = 14.dp
    val practiceHeroBackCardOffsetX = 26.dp
    val practiceHeroBackCardOffsetY = (-6).dp
    const val practiceHeroBackCardRotation = 10f
    const val practiceHeroMiddleCardRotation = 6f
    const val practiceHeroFrontCardRotation = -4f
    val practiceHeroSessionTitleTop = WordPracticeSpacing.space3
    val practiceHeroFilterIconSize = 20.dp
    val filterCardsLanguageDirectionSegmentedHeight = 52.dp
    val filterCardsLanguageDirectionArrowSize = 14.dp
    val filterCardsSectionTitleLoadingWidth = 132.dp
    val filterCardsSectionTitleLoadingHeight = 22.dp
    val filterCardsCountChipHorizontalPadding = 10.dp
    val filterCardsCountChipShimmerWidthAll = 44.dp
    val filterCardsCountChipShimmerWidthNumeric = 40.dp
    val filterCardsModeRowMinHeight = editCategoriesCardMinHeight
    val filterCardsModeIconCircleSize = 44.dp
    val filterCardsModeIconGraphicSize = 22.dp
    val filterCardsRadioSize = 24.dp
    val filterCardsRadioCheckSize = 14.dp
    val filterCardsFooterBottom = screenBottomActionBottom
    val practiceLoadingSubtitleWidth = 248.dp
    val practiceLoadingChooseCategoryWidth = 144.dp
    val practiceLoadingHeroEyebrowWidth = 112.dp
    val practiceLoadingHeroSessionTitleWidth = 200.dp
    val practiceLoadingHeroSessionTitleHeight = 28.dp
    val practiceContentBottomPadding = WordPracticeSpacing.space4
    val practiceGameplayProgressHeight = 8.dp
    val practiceGameplayIndexBadgeSize = 32.dp
    val practiceGameplayOptionMinHeight = 52.dp
    val practiceGameplayOptionIconSize = 28.dp
    val practiceGameplayStatusIconSize = 16.dp
    val practiceGameplayHintButtonSize = 36.dp
    val practiceGameplayHintIconSize = 20.dp
    val practiceGameplayPromptCardMinHeight = 148.dp
    val practiceGameplayCardRevealMinHeight = 48.dp
    val practiceWritingAnswerFieldHeight = 64.dp
    val practiceGameplayResultRingSize = 124.dp
    val practiceGameplayResultRingStroke = 12.dp
    val practiceGameplayResultStatIconCircle = 36.dp
    /**
     * Space under the butter CTA for the purple glow, kept tight above the home indicator
     * (navigationBarsPadding handles the system inset).
     */
    val practiceGameplayFooterBottom = screenBottomActionBottom
    /** Card Only flashcard min height (content + loading). */
    val practiceGameplayLoadingCardHeight = 176.dp
    /** Writing / Card Only prompt term shimmer (matches large display type). */
    val practiceGameplayLoadingTermHeight = 36.dp
    val practiceGameplayLoadingPromptTitleHeight = 28.dp
    /** Practice complete — breathing room under status bar above the title. */
    val practiceResultHeaderTop = 56.dp
    /** Centered finish dialog card side inset. */
    val practiceResultDialogHorizontalMargin = WordPracticeSpacing.space5
    val practiceResultDialogRingSize = 80.dp
}