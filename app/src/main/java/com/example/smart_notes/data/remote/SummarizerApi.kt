package com.example.smart_notes.data.remote

import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface SummarizerApi {
    // FIXED: Switched to a lighter, faster model that works better on Free Tier
    @POST("models/facebook/bart-large-cnn")
    suspend fun summarizeText(
        @Header("Authorization") token: String,
        @Body request: HuggingFaceRequest
    ): List<HuggingFaceResponse>
}