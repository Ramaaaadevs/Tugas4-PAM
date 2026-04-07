package com.diwan.myprofileapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector


// Semua route didefinisikan di satu tempat (best practice: centralized routes).
// Sealed class memastikan tidak ada typo saat navigasi karena route
// diakses via object, bukan string literal.


sealed class Screen(val route: String) {

    // --- Bottom Nav Tabs ---
    object NoteList : Screen("note_list")
    object Favorites : Screen("favorites")
    object Profile : Screen("profile")

    // --- Stack screens (tidak muncul di bottom nav) ---
    object NoteDetail : Screen("note_detail/{noteId}") {
        fun createRoute(noteId: Int) = "note_detail/$noteId"
    }

    object AddNote : Screen("add_note")

    object EditNote : Screen("edit_note/{noteId}") {
        fun createRoute(noteId: Int) = "edit_note/$noteId"
    }
}


// BottomNavItem: definisi item yang tampil di NavigationBar bawah.
// Dipisah dari Screen karena butuh icon dan label tambahan.

sealed class BottomNavItem(
    val screen: Screen,
    val icon: ImageVector,
    val label: String
) {
    object Notes    : BottomNavItem(Screen.NoteList,  Icons.Default.Home,     "Notes")
    object Favorites: BottomNavItem(Screen.Favorites, Icons.Default.Favorite, "Favorites")
    object Profile  : BottomNavItem(Screen.Profile,   Icons.Default.Person,   "Profile")
}
