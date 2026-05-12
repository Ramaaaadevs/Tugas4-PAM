# Tugas Praktikum Minggu ke 5 — MyProfileApp (Notes + Navigation)

**Nama:** Diwan Ramadhani Dwi Putra  
**NIM:** 123140116  
**Mata Kuliah:** Pengembangan Aplikasi Mobile (IF25-22017)

## Deskripsi

Pengembangan lanjutan dari Notes App minggu sebelumnya, kali ini fokus ke navigasi antar layar. Semua route dikelola lewat `NavController` dan `NavHost`, dengan struktur yang rapi pakai `sealed class` biar nggak ada typo pas navigasi.

Aplikasi punya 3 tab utama di bottom navigation (Notes, Favorites, Profile), plus beberapa screen tambahan yang bisa diakses lewat navigasi stack — seperti detail note, tambah catatan, dan edit catatan. Data antar screen dikirim lewat argument (`noteId` sebagai `Int`), dan state dark mode dikelola dari root via `ProfileViewModel`.

Fitur yang diimplementasikan:
- **Bottom Navigation** — 3 tab: Notes, Favorites, Profile, dengan state aktif yang highlight otomatis
- **Note List → Note Detail** — navigasi dengan passing `noteId` sebagai argument
- **FAB → Add Note** — navigate ke form tambah catatan, kembali ke list setelah simpan
- **Note Detail → Edit Note** — passing `noteId` ke screen edit, update data via ViewModel
- **Back navigation** — semua screen punya tombol back yang proper via `popBackStack()`
- **Dark Mode toggle** — state dikelola di `ProfileViewModel`, affect seluruh MaterialTheme

## Screenshot

<img src="SS.png" width="300">
<img src="SS1.png" width="300">
<img src="SS2.png" width="300">
<img src="SS3.png" width="300">

## Navigation Flow

```
Bottom Navigation Tabs
├── 📝 Notes (NoteList)
│   ├── → NoteDetail (noteId: Int)
│   │   └── → EditNote (noteId: Int)
│   └── FAB → AddNote
├── ❤️ Favorites
│   └── → NoteDetail (noteId: Int)
└── 👤 Profile
    └── → EditProfile (via showEditScreen state)
```

## Struktur Proyek

```
app/src/main/java/com/diwan/myprofileapp/
├── navigation/
│   ├── AppNavigation.kt    → NavHost + Scaffold + BottomNavBar
│   └── Screen.kt           → sealed class Screen & BottomNavItem
├── screens/
│   ├── NoteListScreen.kt   → daftar notes + FAB
│   ├── NoteDetailScreen.kt → detail note, tombol edit & favorit
│   ├── AddNoteScreen.kt    → form tambah catatan baru
│   ├── EditNoteScreen.kt   → form edit catatan (terima noteId)
│   ├── FavoritesScreen.kt  → filter notes yang isFavorite = true
│   ├── ProfileScreen.kt    → profil + dark mode toggle
│   └── EditProfileScreen.kt→ form edit nama & bio
├── viewmodel/
│   ├── NoteViewModel.kt    → CRUD notes dengan StateFlow
│   └── ProfileViewModel.kt → state profil + dark mode
└── data/
    ├── NoteData.kt         → data class Note
    └── Profiledata.kt      → data class ProfileUiState
```

## Cara Menjalankan

1. Clone atau buka proyek di **Android Studio**
2. Pastikan sudah ada:
   - Android Studio Hedgehog atau lebih baru
   - JDK 21
   - Android SDK min API 24
3. Sync Gradle, lalu jalankan ke emulator atau perangkat fisik
4. Aplikasi langsung masuk ke tab Notes

## Dependensi Utama

```toml
androidx-navigation:navigation-compose = "2.7.7"
androidx-lifecycle:lifecycle-viewmodel-compose = "2.8.7"
```
