package com.nak.testingconcepts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    fun loadData() {
        viewModelScope.launch {

            _uiState.value = UiState.Loading

            delay(3000)

            _uiState.value = UiState.Failure("Hey there! I got nothing important")
        }
    }

    private val _uiState = MutableStateFlow<UiState>(UiState.Idle)
    val uiState = _uiState.asStateFlow()

}