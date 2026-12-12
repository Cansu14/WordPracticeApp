package com.example.wordpracticeapp.presentation.profile.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.auth.SignOutUseCaseImpl
import com.example.wordpracticeapp.domain.library.ObserveUserWordsChangesUseCaseImpl
import com.example.wordpracticeapp.domain.profile.GetProfileSummaryUseCaseImpl
import com.example.wordpracticeapp.domain.words.toWordsLoadError
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val getProfileSummary: GetProfileSummaryUseCaseImpl,
    private val signOut: SignOutUseCaseImpl,
    private val observeUserWordsChanges: ObserveUserWordsChangesUseCaseImpl,
    reducer: ProfileReducer,
    initialState: ProfileState = ProfileState(),
) : BaseViewModel<ProfileIntent, ProfileState, ProfileEffect>(
    initialState,
    reducer,
) {
    init {
        viewModelScope.launch {
            observeUserWordsChanges(Unit).collect {
                refreshIfStale()
            }
        }
    }

    override fun sendIntent(event: ProfileIntent) {
        when (event) {
            ProfileIntent.LogOutClicked -> {
                val ready = state.value.status as? ProfileStatus.Ready ?: return
                if (ready.content.logOutInFlight) return
                super.sendIntent(event)
            }

            ProfileIntent.LogOutConfirmed -> {
                val ready = state.value.status as? ProfileStatus.Ready ?: return
                if (ready.content.logOutInFlight) return
                super.sendIntent(event)
                performSignOut()
            }

            else -> {
                super.sendIntent(event)
                when (event) {
                    ProfileIntent.Opened -> loadProfile()
                    ProfileIntent.RetryClicked -> loadProfile()
                    ProfileIntent.ScreenResumed -> refreshIfStale()
                    else -> Unit
                }
            }
        }
    }

    private fun loadProfile() {
        viewModelScope.launch {
            runCatching { getProfileSummary(Unit).first() }
                .onSuccess { summary ->
                    sendIntent(ProfileIntent.LoadSucceeded(summary))
                }.onFailure { throwable ->
                    sendIntent(ProfileIntent.LoadFailed(throwable.toWordsLoadError()))
                }
        }
    }

    private fun refreshIfStale() {
        when (state.value.status) {
            is ProfileStatus.Ready,
            is ProfileStatus.Error,
            -> loadProfile()

            else -> Unit
        }
    }

    private fun performSignOut() {
        viewModelScope.launch {
            runCatching { signOut(Unit).first() }
                .onSuccess { sendIntent(ProfileIntent.LogOutSucceeded) }
                .onFailure { sendIntent(ProfileIntent.LogOutFailed) }
        }
    }
}