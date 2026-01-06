package com.example.bookmanager.data.model

data class Work(
    val key: String,
    val title: String,
    val authors: List<Author>?,
    val cover_id: Int?,
    val first_publish_year: Int?,
    val number_of_pages_median: Int?
)



