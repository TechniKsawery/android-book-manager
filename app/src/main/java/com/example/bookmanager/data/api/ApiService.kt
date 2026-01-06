package com.example.bookmanager.data.api

import com.example.bookmanager.data.model.BooksResponse
import com.example.bookmanager.data.model.WorkDetailResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("subjects/fiction.json")
    suspend fun getBooks(@Query("limit") limit: Int = 20): BooksResponse

    @GET("works/{id}.json")
    suspend fun getWorkDetail(@Path("id") workId: String): WorkDetailResponse
}



