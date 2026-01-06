package com.example.bookmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookmanager.data.model.Work
import com.example.bookmanager.data.model.WorkDetailResponse
import com.example.bookmanager.data.repository.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailViewModel(
    private val repository: BookRepository,
    private val work: Work
) : ViewModel() {
    private val _detail = MutableStateFlow<WorkDetailResponse?>(null)
    val detail: StateFlow<WorkDetailResponse?> = _detail

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _isFavorite = MutableStateFlow(repository.isFavorite(work.key))
    val isFavorite: StateFlow<Boolean> = _isFavorite

    init {
        loadDetail()
    }

    private fun loadDetail() {
        viewModelScope.launch {
            try {
                val workId = work.key.removePrefix("/works/")
                _detail.value = repository.getWorkDetail(workId)
                _isLoading.value = false
            } catch (e: Exception) {
                _isLoading.value = false
            }
        }
    }

    fun toggleFavorite() {
        if (_isFavorite.value) {
            repository.removeFavorite(work.key)
        } else {
            repository.addFavorite(work.key)
        }
        _isFavorite.value = !_isFavorite.value
    }
}
