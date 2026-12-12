package com.example.wordpracticeapp.presentation.profile.viewmodel

import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.domain.profile.ProfileSummary
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull

class ProfileReducerTest {
    private val reducer = ProfileReducer()

    @Test
    fun loadSucceeded_mapsSummaryToReady() {
        val (next, effect) = reducer.reduce(
            ProfileState(),
            ProfileIntent.LoadSucceeded(
                summary = ProfileSummary(
                    displayName = "Elif",
                    email = "elif@example.com",
                    totalWordCount = 5,
                    practiceCorrectCount = 0,
                    practiceWrongCount = 0,
                ),
            ),
        )
        val ready = assertIs<ProfileStatus.Ready>(next.status)
        assertEquals(5, ready.content.totalWordCount)
        assertEquals("Elif", ready.content.displayName)
        assertNull(effect)
    }

    @Test
    fun uiLanguageSelected_emitsChangeEffect() {
        val ready = ProfileState(
            status = ProfileStatus.Ready(
                content = ProfileReadyContent(
                    displayName = "Elif",
                    email = "elif@example.com",
                    totalWordCount = 0,
                    practiceCorrectCount = 0,
                    practiceWrongCount = 0,
                    notificationsEnabled = true,
                ),
            ),
        )
        val (next, effect) = reducer.reduce(
            ready,
            ProfileIntent.UiLanguageOptionSelected(UiLanguage.Turkish),
        )
        assertEquals(ready, next)
        assertEquals(ProfileEffect.UiLanguageChanged(UiLanguage.Turkish), effect)
    }

    @Test
    fun logOutClicked_showsConfirmDialog() {
        val ready = ProfileState(
            status = ProfileStatus.Ready(
                content = ProfileReadyContent(
                    displayName = "Elif",
                    email = "elif@example.com",
                    totalWordCount = 0,
                    practiceCorrectCount = 0,
                    practiceWrongCount = 0,
                    notificationsEnabled = true,
                ),
            ),
        )
        val (next, effect) = reducer.reduce(ready, ProfileIntent.LogOutClicked)
        val content = assertIs<ProfileStatus.Ready>(next.status).content
        assertEquals(true, content.logOutConfirmVisible)
        assertEquals(false, content.logOutInFlight)
        assertNull(effect)
    }

    @Test
    fun logOutConfirmed_startsSignOut() {
        val ready = ProfileState(
            status = ProfileStatus.Ready(
                content = ProfileReadyContent(
                    displayName = "Elif",
                    email = "elif@example.com",
                    totalWordCount = 0,
                    practiceCorrectCount = 0,
                    practiceWrongCount = 0,
                    notificationsEnabled = true,
                    logOutConfirmVisible = true,
                ),
            ),
        )
        val (next, effect) = reducer.reduce(ready, ProfileIntent.LogOutConfirmed)
        val content = assertIs<ProfileStatus.Ready>(next.status).content
        assertEquals(false, content.logOutConfirmVisible)
        assertEquals(true, content.logOutInFlight)
        assertNull(effect)
    }

    @Test
    fun bottomTabHome_emitsNavigateEffect() {
        val (_, effect) = reducer.reduce(
            ProfileState(status = ProfileStatus.Loading),
            ProfileIntent.BottomTabSelected(WordPracticeMainTab.Home),
        )
        assertEquals(ProfileEffect.NavigateToHome, effect)
    }
}