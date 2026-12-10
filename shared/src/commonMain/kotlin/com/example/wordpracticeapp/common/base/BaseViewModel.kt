package com.example.wordpracticeapp.common.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel<Intent : Reducer.Intent, State : Reducer.State, Effect : Reducer.Effect>(
    initialState: State,
    private val reducer: Reducer<Intent, State, Effect>,
) : ViewModel() {

    private val _state: MutableStateFlow<State> = MutableStateFlow(initialState)
    val state: StateFlow<State>
        get() = _state.asStateFlow()

    private val _effect = MutableSharedFlow<Effect>()
    val effect: SharedFlow<Effect> = _effect.asSharedFlow()

    open fun sendIntent(event: Intent) {
        val (newState, effect) = reducer.reduce(_state.value, event)
        updateState(newState)
        effect?.let { sendEffect(it) }
    }

    private fun updateState(newState: State) {
        _state.value = newState
    }

    private fun sendEffect(effect: Effect) = viewModelScope.launch { _effect.emit(effect) }
}