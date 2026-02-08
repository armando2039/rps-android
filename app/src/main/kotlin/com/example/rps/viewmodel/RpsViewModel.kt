package com.example.rps.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rps.data.model.RpsMove
import com.example.rps.data.model.RpsPlayResponse
import com.example.rps.data.repository.RpsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class RpsUiState {
    data object Idle : RpsUiState()
    data object Loading : RpsUiState()
    data class Success(val result: RpsPlayResponse) : RpsUiState()
    data class Error(val message: String) : RpsUiState()
}

class RpsViewModel(private val repository: RpsRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<RpsUiState>(RpsUiState.Idle)
    val uiState: StateFlow<RpsUiState> = _uiState.asStateFlow()

    fun play(move: RpsMove) {
        _uiState.value = RpsUiState.Loading
        viewModelScope.launch {
            try {
                val result = repository.play(move)
                _uiState.value = RpsUiState.Success(result)
            } catch (e: Exception) {
                _uiState.value = RpsUiState.Error(e.message ?: "Error de red")
            }
        }
    }
}
