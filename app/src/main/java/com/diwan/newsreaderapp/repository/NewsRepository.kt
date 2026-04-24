package com.diwan.newsreader.repository

import com.diwan.newsreader.data.Article
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

/**
 * NewsRepository: layer abstraksi antara data source (API) dan ViewModel.
 *
 * Prinsip Repository Pattern:
 * - ViewModel tidak perlu tahu dari mana data berasal (API, database, cache)
 * - ViewModel cukup memanggil fungsi di repository dan menerima hasilnya
 * - Jika suatu saat sumber data berubah, hanya file ini yang perlu diubah
 *
 * Menggunakan Kotlin Result<T> sebagai return type agar success dan failure
 * bisa di-handle secara eksplisit tanpa try-catch di ViewModel.
 *
 * API yang dipakai: JSONPlaceholder (https://jsonplaceholder.typicode.com)
 * - Gratis, tidak butuh API key
 * - Endpoint /posts mengembalikan 100 artikel dummy
 */
class NewsRepository(private val client: HttpClient) {

    private val baseUrl = "https://jsonplaceholder.typicode.com"

    /**
     * Mengambil semua artikel dari API.
     *
     * @return Result.success berisi List<Article> jika berhasil,
     *         Result.failure berisi Exception jika gagal (network error, timeout, dsb)
     */
    suspend fun getArticles(): Result<List<Article>> {
        return try {
            // Ktor melakukan GET request dan otomatis parse JSON ke List<Article>
            // berkat ContentNegotiation + @Serializable pada data class
            val articles: List<Article> = client.get("$baseUrl/posts").body()
            Result.success(articles)
        } catch (e: Exception) {
            // Tangkap semua exception: NoInternetException, SerializationException, dll
            Result.failure(e)
        }
    }

    /**
     * Mengambil satu artikel berdasarkan id.
     *
     * @param id id artikel yang ingin diambil
     * @return Result.success berisi Article jika ditemukan,
     *         Result.failure jika gagal (404, network error, dsb)
     */
    suspend fun getArticleById(id: Int): Result<Article> {
        return try {
            val article: Article = client.get("$baseUrl/posts/$id").body()
            Result.success(article)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
