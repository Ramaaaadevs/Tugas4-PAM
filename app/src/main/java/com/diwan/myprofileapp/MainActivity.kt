package com.diwan.myprofileapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.diwan.myprofileapp.navigation.AppNavigation
import com.diwan.myprofileapp.viewmodel.ProfileViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // ProfileViewModel tetap dibuat di sini agar state Dark Mode
            // bisa terbaca oleh MaterialTheme di level root.
            val profileViewModel: ProfileViewModel = viewModel()
            val uiState by profileViewModel.uiState.collectAsState()

            val colorScheme = if (uiState.isDarkMode) darkColorScheme() else lightColorScheme()

            MaterialTheme(colorScheme = colorScheme) {
                Surface {
                    // SEKARANG: Panggil AppNavigation sebagai entry point utama.
                    // ProfileScreen akan dipanggil secara otomatis oleh AppNavigation
                    // ketika kamu menekan tab "Profile".
                    AppNavigation(profileViewModel = profileViewModel)
                }
            }
        }
    }
}