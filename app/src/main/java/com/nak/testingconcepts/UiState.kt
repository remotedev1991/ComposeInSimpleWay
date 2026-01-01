package com.nak.testingconcepts

sealed class UiState {
    object Idle: UiState()
    object Loading: UiState()
    data class Success(val data: String): UiState()
    data class Failure(val message: String): UiState()
}