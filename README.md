# 🌸 To Do Ceria – Aplikasi Manajemen Tugas

**To Do Ceria** adalah aplikasi manajemen tugas berbasis Android yang dikembangkan untuk membantu pengguna mengatur aktivitas sehari-hari secara lebih terstruktur, praktis, dan menyenangkan.

Aplikasi ini memungkinkan pengguna membuat daftar tugas, menentukan prioritas, mengatur jadwal, serta memantau penyelesaian tugas. To Do Ceria dikembangkan menggunakan Kotlin, Jetpack Compose, Room Database, dan Firebase.

## 📱 Informasi Aplikasi

| Informasi | Keterangan |
|---|---|
| Nama Aplikasi | To Do Ceria |
| Versi | 1.0.0 |
| Platform | Android |
| Bahasa Pemrograman | Kotlin |
| Minimum Android | Android 7.0 (API 24) |
| Target Android | Android 14 (API 34) |
| Arsitektur | MVVM |
| UI Framework | Jetpack Compose |

## ✨ Fitur Utama

Aplikasi To Do Ceria memiliki beberapa fitur utama, yaitu:

1. **Registrasi Akun** – Pengguna dapat membuat akun baru menggunakan email dan password.
2. **Login dan Autentikasi** – Pengguna dapat masuk menggunakan akun yang telah terdaftar melalui Firebase Authentication.
3. **Dashboard Daily Task** – Menampilkan daftar tugas berdasarkan hari.
4. **Tambah Tugas** – Pengguna dapat membuat tugas baru dengan judul, deskripsi, tanggal, dan waktu.
5. **Prioritas Tugas** – Pengguna dapat menentukan tingkat prioritas tugas.
6. **Tandai Tugas Selesai** – Pengguna dapat mengubah status tugas setelah menyelesaikannya.
7. **Hapus Tugas** – Pengguna dapat menghapus tugas yang tidak diperlukan.
8. **Profil dan Avatar** – Pengguna dapat melihat dan mengatur informasi profil serta avatar.
9. **Pengaturan Akun** – Tersedia fitur mengubah profil, mengubah password, dan logout.
10. **Penyimpanan dan Sinkronisasi Data** – Menggunakan Room Database untuk penyimpanan lokal dan Cloud Firestore untuk penyimpanan serta sinkronisasi data.

## 🛠️ Teknologi yang Digunakan

Berikut teknologi yang digunakan dalam pengembangan aplikasi:

| Teknologi | Kegunaan |
|---|---|
| Kotlin | Bahasa pemrograman utama |
| Android Studio | IDE pengembangan aplikasi |
| Jetpack Compose | Membangun antarmuka pengguna |
| Room Database | Penyimpanan data lokal |
| Firebase Authentication | Autentikasi pengguna |
| Cloud Firestore | Penyimpanan data cloud |
| MVVM | Pola arsitektur aplikasi |
| StateFlow | Pengelolaan dan pengamatan perubahan state |
| Gradle | Pengelolaan build dan dependensi |

## 🏗️ Arsitektur Aplikasi

To Do Ceria menerapkan arsitektur **Model-View-ViewModel (MVVM)** yang memisahkan tampilan, logika aplikasi, dan pengelolaan data.

Struktur arsitektur terdiri dari:

- **Presentation Layer:** Menampilkan antarmuka aplikasi menggunakan Jetpack Compose.
- **ViewModel Layer:** Mengelola logika aplikasi dan state melalui TodoViewModel.
- **Data Layer:** Mengelola penyimpanan dan pengambilan data menggunakan Room Database dan FirebaseRepository.

Pemisahan tersebut bertujuan membuat kode program lebih terstruktur, mudah dipelihara, dan dikembangkan.

## 📋 Persyaratan Sistem

Sebelum menjalankan proyek, pastikan perangkat pengembangan memiliki:

- Android Studio.
- Android SDK API 24 atau lebih tinggi untuk target perangkat.
- JDK 17.
- Koneksi internet untuk mengakses layanan Firebase.
- File konfigurasi Firebase `google-services.json` yang sesuai dengan proyek.

## 🚀 Cara Instalasi dan Menjalankan Aplikasi

Ikuti langkah-langkah berikut untuk menjalankan To Do Ceria:

**1. Clone Repository**

Buka terminal atau CMD, kemudian jalankan:

```bash
git clone https://github.com/auliavndr/uas-pemrograman-bergerak.git
```

**2. Buka Proyek**

- Jalankan Android Studio.
- Pilih menu Open.
- Pilih folder hasil clone repository.
- Tunggu proses Gradle Sync sampai selesai.

**3. Konfigurasi Firebase**

Pastikan file `google-services.json` tersedia di dalam folder `app/` dan sesuai dengan konfigurasi proyek Firebase yang digunakan.

**4. Jalankan Aplikasi**

- Hubungkan perangkat Android atau jalankan emulator.
- Pilih perangkat pada Android Studio.
- Klik tombol Run (▶).
- Tunggu hingga aplikasi To Do Ceria berhasil dijalankan.

## 📂 Struktur Proyek

Struktur utama proyek secara umum terdiri dari:

```text
uas-pemrograman-bergerak/
│
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── ...
│   │       └── res/
│   │
│   ├── build.gradle.kts
│   └── google-services.json
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

## 👥 Pengembang

Aplikasi To Do Ceria dikembangkan sebagai proyek Ujian Akhir Semester (UAS) mata kuliah Pemrograman Bergerak, Program Studi Sistem Informasi, Fakultas Ilmu Komputer, Universitas Sriwijaya.

**Repository:**  
https://github.com/auliavndr/uas-pemrograman-bergerak

## 📌 Catatan

Aplikasi ini dikembangkan sebagai proyek akademik untuk menerapkan konsep pengembangan aplikasi Android menggunakan Kotlin, Jetpack Compose, database lokal, dan layanan Firebase.
