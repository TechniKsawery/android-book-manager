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

    init {
        loadFavorites()
    }

    private fun loadFavorites() {
        viewModelScope.launch {
            try {
                val favoriteIds = repository.getFavorites()
                if (favoriteIds.isNotEmpty()) {
                    val allBooks = repository.getBooks().works
                    _favorites.value = allBooks.filter { favoriteIds.contains(it.key) }
                }
                _isLoading.value = false
            } catch (e: Exception) {
                _isLoading.value = false
            }
        }
    }
}
