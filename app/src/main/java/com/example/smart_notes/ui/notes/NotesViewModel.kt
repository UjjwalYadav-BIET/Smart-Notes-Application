package com.example.smart_notes.ui.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smart_notes.data.local.Note
import com.example.smart_notes.data.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class NotesViewModel @Inject constructor(
    private val repository: NoteRepository
) : ViewModel() {

    // Search State
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    // Notes List
    val notes: StateFlow<List<Note>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isBlank()) repository.getAllNotes()
            else repository.searchNotes(query)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _currentNote = MutableStateFlow<Note?>(null)
    val currentNote = _currentNote.asStateFlow()

    // --- UNDO DELETE LOGIC ---
    private var recentlyDeletedNote: Note? = null

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun getNote(id: Int) {
        viewModelScope.launch {
            _currentNote.value = repository.getNoteById(id)
        }
    }

    fun saveNote(title: String, content: String, id: Int = 0) {
        viewModelScope.launch {
            val note = Note(id = id, title = title, content = content)
            repository.insertNote(note)
        }
    }

    // Modified delete to save the note first
    fun deleteNote(note: Note) {
        recentlyDeletedNote = note
        viewModelScope.launch { repository.deleteNote(note) }
    }

    // New function to restore the note
    fun undoDelete() {
        recentlyDeletedNote?.let { note ->
            viewModelScope.launch { repository.insertNote(note) }
        }
    }

    fun togglePin(note: Note) {
        viewModelScope.launch {
            repository.insertNote(note.copy(isPinned = !note.isPinned))
        }
    }

    fun summarizeCurrentText(content: String, onResult: (String) -> Unit) {
        viewModelScope.launch {
            val summary = repository.summarizeNote(content)
            onResult(summary)
        }
    }
}