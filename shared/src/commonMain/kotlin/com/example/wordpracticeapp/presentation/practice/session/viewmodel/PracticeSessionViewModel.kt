package com.example.wordpracticeapp.presentation.practice.session.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.practice.ClearPendingPracticeSessionLaunchUseCaseImpl
import com.example.wordpracticeapp.domain.practice.GetPendingPracticeSessionLaunchUseCaseImpl
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class PracticeSessionViewModel(
    private val getPendingPracticeSessionLaunch: GetPendingPracticeSessionLaunchUseCaseImpl,
    private val clearPendingPracticeSessionLaunch: ClearPendingPracticeSessionLaunchUseCaseImpl,
    reducer: PracticeSessionReducer,
) : BaseViewModel<PracticeSessionIntent, PracticeSessionState, PracticeSessionEffect>(
    initialState = PracticeSessionState(),
    reducer = reducer,
) {
    override fun sendIntent(event: PracticeSessionIntent) {
        when (event) {
            PracticeSessionIntent.Opened -> {
                super.sendIntent(event)
                loadPendingLaunch()
            }

            PracticeSessionIntent.BackClicked -> {
                viewModelScope.launch {
                    clearPendingPracticeSessionLaunch(Unit).first()
                    super.sendIntent(event)
                }
            }

            else -> super.sendIntent(event)
        }
    }

    private fun loadPendingLaunch() {
        viewModelScope.launch {
            runCatching { getPendingPracticeSessionLaunch(Unit).first() }
                .onSuccess { launch ->
                    if (launch == null) {
                        sendIntent(PracticeSessionIntent.LaunchLoadFailed)
                    } else {
                        sendIntent(PracticeSessionIntent.LaunchLoadSucceeded(launch))
                    }
                }
                .onFailure {
                    sendIntent(PracticeSessionIntent.LaunchLoadFailed)
                }
        }
    }
}