package com.diwan.myprofileapp.data


// DATA CLASS: Note
// Model data untuk satu catatan.
// id digunakan sebagai key saat navigasi ke Detail dan Edit.

data class Note(
    val id: Int,
    val title: String,
    val content: String,
    val isFavorite: Boolean = false
)
