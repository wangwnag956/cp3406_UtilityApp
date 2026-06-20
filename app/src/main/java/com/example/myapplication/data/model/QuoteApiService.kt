package com.example.myapplication.data

import com.example.myapplication.data.model.QuoteDto
import retrofit2.http.GET

interface QuoteApiService {
    @GET("api/random")
    suspend fun getRandomQuote(): List<QuoteDto>
}