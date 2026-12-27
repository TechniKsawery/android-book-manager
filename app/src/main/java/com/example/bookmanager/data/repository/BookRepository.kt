package com.example.bookmanager.data.repository

import com.example.bookmanager.data.api.ApiService
import com.example.bookmanager.data.model.BooksResponse
import com.example.bookmanager.data.model.Work
import com.example.bookmanager.data.model.WorkDetailResponse

class BookRepository(
    private val api: ApiService,
    private val storage: FavoritesStorage
) {
    suspend fun getBooks(): BooksResponse = api.getBooks()

    suspend fun getWorkDetail(key: String): WorkDetailResponse =
        api.getWorkDetail(key.removePrefix("/works/"))

    /** Lista z API z czasem się zmienia, więc brakujące ulubione są pobierane pojedynczo. */
    suspend fun getFavoriteBooks(): List<Work> {
        val favorites = getFavorites()
        if (favorites.isEmpty()) return emptyList()

        val listed = getBooks().works.filter { it.key in favorites }
        val missing = favorites - listed.map { it.key }.toSet()
        return listed + missing.map { key ->
            val detail = getWorkDetail(key)
            Work(
                key = key,
                title = detail.title.orEmpty(),
                authors = null,
                cover_id = detail.covers?.firstOrNull(),
                first_publish_year = null,
                number_of_pages_median = null
            )
        }
    }

    fun getFavorites(): Set<String> = storage.load()

    fun isFavorite(id: String): Boolean = id in getFavorites()

    fun addFavorite(id: String) = storage.save(getFavorites() + id)

    fun removeFavorite(id: String) = storage.save(getFavorites() - id)
}
