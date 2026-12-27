package com.example.bookmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookmanager.data.model.Work
import com.example.bookmanager.data.repository.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

internal const val CONNECTION_ERROR = "Nie udało się pobrać książek. Sprawdź połączenie z internetem."

class HomeViewModel(private val repository: BookRepository) : ViewModel() {
    private val _books = MutableStateFlow<List<Work>>(emptyList())
    val books: StateFlow<List<Work>> = _books

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        loadBooks()
    }

    fun loadBooks() {
        _isLoading.value = true
        _error.value = null
        viewModelScope.launch {
            try {
                val response = repository.getBooks()
                _books.value = response.works
                _isLoading.value = false
            } catch (e: Exception) {
                _error.value = CONNECTION_ERROR
                _isLoading.value = false
            }
        }
    }
}
