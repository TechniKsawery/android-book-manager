package com.example.bookmanager.data.model

import com.google.gson.annotations.SerializedName

data class WorkDetailResponse(
    val title: String?,
    val description: Any?,
    val covers: List<Int>?,
    @SerializedName("first_publish_date")
    val firstPublishDate: String?,
    val subjects: List<String>?
) {
    /** Open Library zwraca opis jako tekst albo jako obiekt {"type": ..., "value": ...}. */
    val descriptionText: String?
        get() = when (description) {
            is String -> description
            is Map<*, *> -> description["value"] as? String
            else -> null
        }
}

