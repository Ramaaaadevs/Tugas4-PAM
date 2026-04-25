package com.diwan.newsreaderapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.diwan.newsreaderapp.navigation.NavGraph
import com.diwan.newsreaderapp.ui.theme.NewsreaderappTheme

/**
 * MainActivity: entry point aplikasi.
 *
 * Cukup memanggil NavGraph — semua routing dan screen
 * dikelola di dalam NavGraph.kt.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsreaderappTheme {
                NavGraph()
            }
        }
    }
}