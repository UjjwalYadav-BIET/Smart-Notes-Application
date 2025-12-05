package com.example.smart_notes.data.remote

// 1. Send this
data class HuggingFaceRequest(
    val inputs: String
)

// 2. Receive this
data class HuggingFaceResponse(
    val summary_text: String
)