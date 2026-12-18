# Habit Tracker App - ANMP (UAS)

Aplikasi pencatat kebiasaan (*Habit Tracker*) berbasis Android yang dibangun menggunakan **Kotlin**, menerapkan arsitektur **MVVM (Model-View-ViewModel)**, **Room Persistence Library**, **Data Binding**, dan **Jetpack Navigation Component**.

---

## 🚀 Fitur Utama
- **Autentikasi, Auto-Login & Logout**:
    - Validasi *login* menggunakan database lokal Room (akun default: `student` / `123`).
    - **Auto-Login** berbasis `SharedPreferences` sehingga sesi pengguna tetap aktif meskipun aplikasi ditutup paksa (*force close*).
    - Tombol **Logout** di halaman Dashboard untuk menghapus sesi dan kembali ke halaman Login dengan membersihkan *back stack*.
- **Dashboard & Pelacakan Progres (Data Binding)**:
    - Menampilkan daftar *habit* menggunakan `RecyclerView` dengan **Attribute Binding** dan **Listener Binding**.
    - Tombol `+` dan `-` untuk memperbarui progres secara langsung dan menyimpannya ke Room Database.
    - Status otomatis berubah dari **In Progress** (ungu) menjadi **Completed** (hijau) saat target tercapai.
- **Create Habit**: Menambahkan kebiasaan baru lengkap dengan nama, deskripsi, target (*goal*), satuan (*unit*), dan pilihan ikon (*Water, Fitness, Read, Meditation*).
- **Edit Habit (Two-Way Data Binding)**:
    - Klik judul *habit* di Dashboard untuk membuka halaman **Update Habit** menggunakan **Navigation Safe Args** (`habitId`).
    - Menerapkan **Two-Way Data Binding** (`@={...}`) dan `@InverseMethod` (`Converter.kt`) untuk mengedit data secara langsung dan menyimpannya kembali ke database.

---

## 🛠️ Tech Stack & Arsitektur
- **Bahasa**: Kotlin
- **Arsitektur**: MVVM (Model-View-ViewModel)
- **Database Lokal**: Room Persistence Library (`2.7.1`) — Entitas `User` & `Habit`
- **State & UI**: `LiveData`, `AndroidViewModel`, Material Design, View Binding & Data Binding (One-Way, Two-Way, Listener Binding)
- **Session Management**: `SharedPreferences`
- **Navigasi**: Android Jetpack Navigation Component (`nav_graph.xml`) & Safe Args

---

## 📁 Struktur Proyek

- **`com.mchzainuri.anmp`**
    - **`model/`**
        - `Converter.kt` - Konversi `Int` ↔ `String` untuk Two-Way Data Binding
        - `Habit.kt` - Entity Room untuk data habit
        - `HabitDao.kt` - Query CRUD tabel habit
        - `HabitDatabase.kt` - Konfigurasi Room Database
        - `User.kt` - Entity Room untuk data user
        - `UserDao.kt` - Query autentikasi user
    - **`viewmodel/`**
        - `HabitViewModel.kt` - Logika bisnis, operasi Room, & sesi `SharedPreferences`
    - **`view/`**
        - `MainActivity.kt`
        - `LoginFragment.kt`
        - `DashboardFragment.kt`
        - `CreateHabitFragment.kt`
        - `EditHabitFragment.kt`
        - `HabitAdapter.kt` - `RecyclerView.Adapter` + `HabitClickListener`

---

## 👥 Anggota Kelompok
- **160425188** - MOCHAMAD ZAINURI - s160425188-dotcom
- **160425187** - ILHAM AKBAR AR-REZA - s160425187-source