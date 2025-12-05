package com.example.smart_notes.data.repository

import com.example.smart_notes.data.local.Note
import com.example.smart_notes.data.local.NoteDao
import com.example.smart_notes.data.remote.*
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NoteRepository @Inject constructor(
    private val noteDao: NoteDao,
    private val api: SummarizerApi
) {
    // --- PASTE YOUR HUGGING FACE TOKEN HERE ---
    // It must start with "Bearer " followed by your key
    private val apiToken = "Bearer PASTE_YOUR_KEY_HERE"

    // --- DATABASE OPS (Unchanged) ---
    fun getAllNotes() = noteDao.getAllNotes()
    fun searchNotes(query: String) = noteDao.searchNotes(query)
    suspend fun getNoteById(id: Int) = noteDao.getNoteById(id)
    suspend fun insertNote(note: Note) = noteDao.insertNote(note)
    suspend fun deleteNote(note: Note) = noteDao.deleteNote(note)

    // --- NEW HUGGING FACE SUMMARIZER ---
    suspend fun summarizeNote(content: String): String {
        return try {
            // 1. Create Request
            val request = HuggingFaceRequest(inputs = content)

            // 2. Call API
            val response = api.summarizeText(apiToken, request)

            // 3. Extract Text
            if (response.isNotEmpty()) {
                response[0].summary_text
            } else {
                "No summary generated."
            }

        } catch (e: Exception) {
            "Error: ${e.localizedMessage} (Check internet or token)"
        }
    }
}