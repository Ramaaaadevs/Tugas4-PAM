package com.diwan.newsreader.data

/**
 * UiState: sealed class untuk merepresentasikan 3 kemungkinan state UI saat networking.
 *
 * Dengan sealed class, compiler Kotlin memastikan semua state di-handle di `when` expression
 * — tidak ada state yang terlewat (exhaustive check).
 *
 * Generic type T memungkinkan UiState dipakai untuk berbagai jenis data,
 * tidak hanya List<Article>.
 *
 * Penggunaan:
 *   is UiState.Loading → tampilkan progress indicator
 *   is UiState.Success → tampilkan data
 *   is UiState.Error   → tampilkan pesan error + tombol retry
 */
sealed class UiState<out T> {

    /** State awal dan saat data sedang diambil dari API */
    object Loading : UiState<Nothing>()

    /** State saat API berhasil dan data siap ditampilkan */
    data class Success<T>(val data: T) : UiState<T>()

    /** State saat terjadi error (network, timeout, parse, dsb) */
    data class Error(val message: String) : UiState<Nothing>()
}
