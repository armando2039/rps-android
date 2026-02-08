package com.example.rps.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.rps.data.repository.RpsRepository

class RpsViewModelFactory(private val repository: RpsRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RpsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RpsViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
