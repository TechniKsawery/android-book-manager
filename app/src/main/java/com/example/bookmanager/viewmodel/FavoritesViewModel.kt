package com.example.bookmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookmanager.data.model.Work
import com.example.bookmanager.data.repository.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel(private val repository: BookRepository) : ViewModel() {
    private val _favorites = MutableStateFlow<List<Work>>(emptyList())
    val favorites: StateFlow<List<Work>> = _favorites

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    /** Wywoływane przy każdym wejściu na ekran, bo ulubione można zmienić w szczegółach książki. */
    fun loadFavorites() {
        _error.value = null
        viewModelScope.launch {
            try {
                _favorites.value = repository.getFavoriteBooks()
            } catch (e: Exception) {
                _error.value = CONNECTION_ERROR
            }
            _isLoading.value = false
        }
    }
}
