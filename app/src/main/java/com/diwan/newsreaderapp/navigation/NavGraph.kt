package com.diwan.newsreaderapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.diwan.newsreader.viewmodel.NewsViewModel
import com.diwan.newsreaderapp.screens.DetailScreen
import com.diwan.newsreaderapp.screens.NewsListScreen

/**
 * Konstanta route agar tidak pakai magic string di mana-mana.
 */
object Routes {
    const val NEWS_LIST = "news_list"
    const val DETAIL = "detail/{articleId}"

    fun detailRoute(articleId: Int) = "detail/$articleId"
}

/**
 * NavGraph: mendefinisikan semua destinasi navigasi aplikasi.
 *
 * Menggunakan satu ViewModel yang di-share antara NewsListScreen dan DetailScreen
 * agar state list tidak hilang saat user navigasi ke detail dan kembali.
 *
 * Flow navigasi:
 *   NewsListScreen → (klik artikel) → DetailScreen → (tombol back) → NewsListScreen
 */
@Composable
fun NavGraph() {
    val navController = rememberNavController()

    // Satu ViewModel di-share agar state list tetap ada saat back dari detail
    val viewModel: NewsViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.NEWS_LIST
    ) {
        // ── Layar 1: Daftar Artikel ──────────────────────────────────────
        composable(Routes.NEWS_LIST) {
            NewsListScreen(
                viewModel = viewModel,
                onArticleClick = { articleId ->
                    navController.navigate(Routes.detailRoute(articleId))
                }
            )
        }

        // ── Layar 2: Detail Artikel ──────────────────────────────────────
        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("articleId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val articleId = backStackEntry.arguments?.getInt("articleId") ?: return@composable

            DetailScreen(
                articleId = articleId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
