package com.example.wordpracticeapp.presentation.practiceresult.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.practice.GetPendingPracticeResultUseCaseImpl
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class PracticeResultViewModel(
    private val getPendingPracticeResult: GetPendingPracticeResultUseCaseImpl,
    reducer: PracticeResultReducer,
) : BaseViewModel<PracticeResultIntent, PracticeResultState, PracticeResultEffect>(
    initialState = PracticeResultState(),
    reducer = reducer,
) {
    override fun sendIntent(event: PracticeResultIntent) {
        when (event) {
            PracticeResultIntent.Opened -> {
                super.sendIntent(event)
                loadResult()
            }

            else -> super.sendIntent(event)
        }
    }

    private fun loadResult() {
        viewModelScope.launch {
            runCatching { getPendingPracticeResult(Unit).first() }
                .onSuccess { result ->
                    if (result == null) {
                        sendIntent(PracticeResultIntent.ResultLoadFailed(PracticeGameplayError.LoadFailed))
                    } else {
                        sendIntent(PracticeResultIntent.ResultLoadSucceeded(result))
                    }
                }
                .onFailure {
                    sendIntent(PracticeResultIntent.ResultLoadFailed(PracticeGameplayError.LoadFailed))
                }
        }
    }
}
