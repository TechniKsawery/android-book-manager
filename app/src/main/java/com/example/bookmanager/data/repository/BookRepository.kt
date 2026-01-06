package com.example.bookmanager.data.repository

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.bookmanager.data.api.RetrofitInstance
import com.example.bookmanager.data.model.BooksResponse
import com.example.bookmanager.data.model.WorkDetailResponse

class BookRepository(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("BookManagerPrefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_FAVORITES = "favorites_list"
    }

    suspend fun getBooks(): BooksResponse {
        return RetrofitInstance.api.getBooks()
    }

    suspend fun getWorkDetail(workId: String): WorkDetailResponse {
        return RetrofitInstance.api.getWorkDetail(workId)
    }

    fun saveFavorites(favorites: Set<String>) {
        sharedPreferences.edit { putStringSet(KEY_FAVORITES, favorites) }
    }

    fun getFavorites(): Set<String> {
        return sharedPreferences.getStringSet(KEY_FAVORITES, emptySet()) ?: emptySet()
    }

    fun addFavorite(id: String) {
        val favorites = getFavorites().toMutableSet()
        favorites.add(id)
        saveFavorites(favorites)
    }

    fun removeFavorite(id: String) {
        val favorites = getFavorites().toMutableSet()
        favorites.remove(id)
        saveFavorites(favorites)
    }

    fun isFavorite(id: String): Boolean {
        return getFavorites().contains(id)
    }
}

