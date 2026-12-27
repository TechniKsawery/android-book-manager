package com.example.bookmanager.data.repository

import android.content.Context
import androidx.core.content.edit

/** Zapamiętuje klucze ulubionych książek. */
interface FavoritesStorage {
    fun load(): Set<String>
    fun save(favorites: Set<String>)
}

class PreferencesFavoritesStorage(context: Context) : FavoritesStorage {
    private val preferences = context.getSharedPreferences("BookManagerPrefs", Context.MODE_PRIVATE)

    override fun load(): Set<String> =
        preferences.getStringSet(KEY_FAVORITES, emptySet()).orEmpty()

    override fun save(favorites: Set<String>) {
        preferences.edit { putStringSet(KEY_FAVORITES, favorites) }
    }

    private companion object {
        const val KEY_FAVORITES = "favorites_list"
    }
}
