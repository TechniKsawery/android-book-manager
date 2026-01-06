package com.example.bookmanager.data.model

import com.google.gson.annotations.SerializedName

data class WorkDetailResponse(
    val title: String?,
    val description: Any?,
    val covers: List<Int>?,
    @SerializedName("first_publish_date")
    val firstPublishDate: String?,
    val subjects: List<String>?
)

