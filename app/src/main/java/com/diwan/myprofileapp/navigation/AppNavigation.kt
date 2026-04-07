package com.diwan.myprofileapp.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.lifecycle.viewmodel.compose.viewModel
import com.diwan.myprofileapp.screens.*
import com.diwan.myprofileapp.viewmodel.NoteViewModel
import com.diwan.myprofileapp.viewmodel.ProfileViewModel


// AppNavigation: entry point navigasi seluruh aplikasi.
// Scaffold di sini agar BottomBar konsisten di semua bottom nav tab.

@Composable
fun AppNavigation(
    profileViewModel: ProfileViewModel
) {
    val navController = rememberNavController()

    // NoteViewModel di-create di sini agar data tidak hilang saat pindah tab
    val noteViewModel: NoteViewModel = viewModel()

    Scaffold(
        bottomBar = {
            BottomNavBar(navController = navController)
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = Screen.NoteList.route,
            modifier = Modifier.padding(paddingValues)
        ) {

            // --- Bottom Nav Tab: Notes ---
            composable(Screen.NoteList.route) {
                NoteListScreen(
                    viewModel = noteViewModel,
                    onNoteClick = { noteId ->
                        navController.navigate(Screen.NoteDetail.createRoute(noteId))
                    },
                    onAddClick = {
                        navController.navigate(Screen.AddNote.route)
                    }
                )
            }

            // --- Bottom Nav Tab: Favorites ---
            composable(Screen.Favorites.route) {
                FavoritesScreen(
                    viewModel = noteViewModel,
                    onNoteClick = { noteId ->
                        navController.navigate(Screen.NoteDetail.createRoute(noteId))
                    }
                )
            }

            // --- Bottom Nav Tab: Profile ---
            composable(Screen.Profile.route) {
                // ProfileScreen sekarang diambil dari package .screens.*
                ProfileScreen(viewModel = profileViewModel)
            }

            // --- Stack Screen: Note Detail ---
            composable(
                route = Screen.NoteDetail.route,
                arguments = listOf(
                    navArgument("noteId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val noteId = backStackEntry.arguments?.getInt("noteId") ?: return@composable
                NoteDetailScreen(
                    noteId = noteId,
                    viewModel = noteViewModel,
                    onBack = { navController.popBackStack() },
                    onEdit = { id ->
                        navController.navigate(Screen.EditNote.createRoute(id))
                    }
                )
            }

            // --- Stack Screen: Add Note ---
            composable(Screen.AddNote.route) {
                AddNoteScreen(
                    viewModel = noteViewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            // --- Stack Screen: Edit Note ---
            composable(
                route = Screen.EditNote.route,
                arguments = listOf(
                    navArgument("noteId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val noteId = backStackEntry.arguments?.getInt("noteId") ?: return@composable
                EditNoteScreen(
                    noteId = noteId,
                    viewModel = noteViewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

@Composable
fun BottomNavBar(navController: NavController) {
    val items = listOf(
        BottomNavItem.Notes,
        BottomNavItem.Favorites,
        BottomNavItem.Profile
    )

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.screen.route,
                onClick = {
                    navController.navigate(item.screen.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) }
            )
        }
    }
}