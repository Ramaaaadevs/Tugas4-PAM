package com.diwan.newsreader.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.diwan.newsreader.data.Article
import com.diwan.newsreader.data.UiState
import com.diwan.newsreader.network.HttpClientFactory
import com.diwan.newsreader.repository.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * NewsViewModel: menjembatani Repository dengan UI (Composable screens).
 *
 * Tanggung jawab ViewModel:
 * - Memanggil repository untuk ambil data
 * - Mengubah hasil menjadi UiState yang bisa di-observe UI
 * - Menyediakan fungsi yang dipanggil saat user interaksi (refresh, detail)
 *
 * ViewModel bertahan saat configuration change (rotasi layar),
 * sehingga data tidak di-fetch ulang setiap kali layar rotate.
 */
class NewsViewModel : ViewModel() {

    // Inisialisasi repository dengan HttpClient dari factory
    private val repository = NewsRepository(HttpClientFactory.create())

    // State untuk daftar artikel (list screen)
    private val _articlesState = MutableStateFlow<UiState<List<Article>>>(UiState.Loading)
    val articlesState: StateFlow<UiState<List<Article>>> = _articlesState.asStateFlow()

    // State untuk detail satu artikel (detail screen)
    private val _detailState = MutableStateFlow<UiState<Article>>(UiState.Loading)
    val detailState: StateFlow<UiState<Article>> = _detailState.asStateFlow()

    // State untuk pull-to-refresh (menandakan sedang refresh di background)
    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    init {
        // Fetch artikel pertama kali saat ViewModel dibuat
        loadArticles()
    }

    /**
     * Mengambil daftar artikel dari repository.
     * Mengubah state ke Loading → Success/Error sesuai hasil.
     */
    fun loadArticles() {
        viewModelScope.launch {
            _articlesState.value = UiState.Loading

            repository.getArticles()
                .onSuccess { articles ->
                    _articlesState.value = UiState.Success(articles)
                }
                .onFailure { error ->
                    _articlesState.value = UiState.Error(
                        error.message ?: "Gagal mengambil data. Cek koneksi internet."
                    )
                }
        }
    }

    /**
     * Pull-to-refresh: fetch ulang tanpa mengubah state ke Loading penuh.
     * Menggunakan flag isRefreshing agar UI tetap tampil saat refresh berlangsung.
     */
    fun refresh() {
        viewModelScope.launch {
            _isRefreshing.value = true

            repository.getArticles()
                .onSuccess { articles ->
                    _articlesState.value = UiState.Success(articles)
                }
                .onFailure { error ->
                    // Saat refresh gagal, state list sebelumnya tetap tampil
                    _articlesState.value = UiState.Error(
                        error.message ?: "Refresh gagal. Cek koneksi internet."
                    )
                }

            _isRefreshing.value = false
        }
    }

    /**
     * Mengambil detail satu artikel berdasarkan id.
     * Dipanggil saat user tap item di list.
     */
    fun loadArticleDetail(id: Int) {
        viewModelScope.launch {
            _detailState.value = UiState.Loading

            repository.getArticleById(id)
                .onSuccess { article ->
                    _detailState.value = UiState.Success(article)
                }
                .onFailure { error ->
                    _detailState.value = UiState.Error(
                        error.message ?: "Gagal mengambil detail artikel."
                    )
                }
        }
    }
}
