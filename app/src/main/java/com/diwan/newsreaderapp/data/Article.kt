package com.diwan.newsreader.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Model data untuk satu artikel berita.
 *
 * Menggunakan @Serializable agar Kotlinx Serialization dapat mengkonversi
 * JSON response dari API menjadi object Kotlin secara otomatis.
 *
 * @SerialName dipakai saat nama field JSON berbeda dengan nama property Kotlin.
 * Contoh: "userId" di JSON → userId di Kotlin (tidak perlu @SerialName karena sama).
 */
@Serializable
data class Article(
    val id: Int,

    @SerialName("userId")
    val userId: Int,

    val title: String,

    // "body" adalah isi artikel dari JSONPlaceholder
    val body: String
) {
    /**
     * Computed property: buat URL gambar placeholder dari id artikel.
     * JSONPlaceholder tidak menyediakan gambar, jadi kita generate dari picsum.
     */
    val imageUrl: String
        get() = "https://picsum.photos/seed/$id/600/300"

    /**
     * Computed property: preview singkat isi artikel (maks 100 karakter).
     * Dipakai di list card agar tidak terlalu panjang.
     */
    val preview: String
        get() = if (body.length > 100) body.take(100) + "..." else body
}
