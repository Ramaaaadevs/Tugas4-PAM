package com.diwan.myprofileapp.viewmodel

import androidx.lifecycle.ViewModel
import com.diwan.myprofileapp.data.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


// VIEWMODEL: NoteViewModel
// Mengelola state daftar notes secara in-memory.
// Data hilang saat app ditutup — sesuai scope tugas minggu ini.

class NoteViewModel : ViewModel() {

    private val _notes = MutableStateFlow(
        // Sample data supaya list tidak kosong saat pertama buka
        listOf(
            Note(id = 1, title = "Belajar Kotlin",    content = "Pelajari sealed class, data class, dan extension functions."),
            Note(id = 2, title = "Tugas PAM",          content = "Implementasi navigasi antar layar dengan NavController.", isFavorite = true),
            Note(id = 3, title = "Review Compose",     content = "State hoisting, recomposition, dan side effects.")
        )
    )
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    // Counter untuk generate id unik saat tambah note baru
    private var nextId = 4

    fun getNoteById(id: Int): Note? = _notes.value.find { it.id == id }

    fun addNote(title: String, content: String) {
        _notes.update { current ->
            current + Note(id = nextId++, title = title.trim(), content = content.trim())
        }
    }

    fun updateNote(id: Int, title: String, content: String) {
        _notes.update { current ->
            current.map { note ->
                if (note.id == id) note.copy(title = title.trim(), content = content.trim())
                else note
            }
        }
    }

    fun deleteNote(id: Int) {
        _notes.update { current -> current.filter { it.id != id } }
    }

    fun toggleFavorite(id: Int) {
        _notes.update { current ->
            current.map { note ->
                if (note.id == id) note.copy(isFavorite = !note.isFavorite)
                else note
            }
        }
    }
}
