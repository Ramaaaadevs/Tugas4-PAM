package com.diwan.newsreader.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/**
 * HttpClientFactory: object singleton untuk membuat instance HttpClient.
 *
 * Dipisahkan dari Repository agar konfigurasi client mudah diganti/di-test.
 * Menggunakan object (bukan class) karena tidak butuh state — murni factory.
 */
object HttpClientFactory {

    /**
     * Membuat dan mengkonfigurasi HttpClient dengan plugin:
     * - ContentNegotiation: agar Ktor tahu cara parse JSON response secara otomatis
     * - Logging: agar request/response tampil di Logcat saat debugging
     */
    fun create(): HttpClient {
        return HttpClient {

            // Plugin ContentNegotiation: menghubungkan Ktor dengan Kotlinx Serialization
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true       // Format JSON indented di log
                    isLenient = true         // Toleran terhadap format JSON tidak standar
                    ignoreUnknownKeys = true // Abaikan field JSON yang tidak ada di data class
                })
            }

            // Plugin Logging: tampilkan detail request & response di Logcat
            install(Logging) {
                level = LogLevel.BODY // Log URL, headers, dan body
            }
        }
    }
}
