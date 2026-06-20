package com.example.myapplication.data

import com.example.myapplication.data.model.QuoteDto

class QuoteRepository(
    private val apiService: QuoteApiService
) {
    suspend fun getMindfulQuote(): QuoteDto {
        val quotes = apiService.getRandomQuote()

        if (quotes.isEmpty()) {
            throw IllegalStateException("No quote was returned from the API.")
        }

        return quotes.first()
    }
}