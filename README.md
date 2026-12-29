# NutriTrack
### Aplikasi Pemantau Kalori dan Nutrisi Harian Berbasis Android

## Daftar Isi
1. [Deskripsi Project](#deskripsi-project)
2. [Tujuan Pengembangan](#tujuan-pengembangan)
3. [Informasi Project](#informasi-project)
4. [Identitas Mahasiswa](#identitas-mahasiswa)
5. [Teknologi yang Digunakan](#teknologi-yang-digunakan)
6. [Fitur Aplikasi](#fitur-aplikasi)
7. [Arsitektur Sistem](#arsitektur-sistem)
8. [Struktur Folder](#struktur-folder)
9. [Persyaratan Sistem](#persyaratan-sistem)
10. [Konfigurasi Project](#konfigurasi-project)
11. [Cara Menjalankan Aplikasi](#cara-menjalankan-aplikasi)
12. [Integrasi Firebase](#integrasi-firebase)
13. [Integrasi Backend dan API](#integrasi-backend-dan-api)
14. [Pengujian Aplikasi](#pengujian-aplikasi)
15. [Progress Pengembangan](#progress-pengembangan)
16. [Riwayat Pengembangan](#riwayat-pengembangan)
17. [Rencana Pengembangan Selanjutnya](#rencana-pengembangan-selanjutnya)
18. [Status Project](#status-project)

---

## Deskripsi Project

NutriTrack merupakan aplikasi mobile berbasis Android yang dikembangkan untuk membantu pengguna memantau asupan kalori dan nutrisi harian melalui pencatatan makanan yang dikonsumsi.

Aplikasi ini menyediakan fitur autentikasi pengguna, pengelolaan koleksi makanan, pencatatan konsumsi makanan, serta pemantauan riwayat konsumsi berdasarkan tanggal.

NutriTrack dikembangkan menggunakan bahasa pemrograman Kotlin dengan Jetpack Compose sebagai framework antarmuka pengguna. Aplikasi terintegrasi dengan Firebase Authentication untuk autentikasi pengguna, serta REST API sebagai penghubung antara aplikasi Android dan layanan penyimpanan data berbasis Firebase Firestore.

Dengan adanya aplikasi ini, pengguna dapat mengelola data makanan dan memantau ringkasan asupan nutrisi melalui satu aplikasi secara praktis.

## Tujuan Pengembangan

Tujuan pengembangan aplikasi NutriTrack adalah:

1. Membantu pengguna mencatat makanan yang dikonsumsi setiap hari.
2. Mempermudah pengelolaan data makanan melalui fitur CRUD.
3. Menyediakan informasi kandungan kalori, protein, karbohidrat, dan lemak.
4. Menyediakan riwayat konsumsi makanan berdasarkan tanggal.
5. Menampilkan ringkasan nutrisi harian dalam dashboard.
6. Menerapkan integrasi aplikasi Android dengan REST API dan Firebase.
7. Mengembangkan aplikasi mobile dengan antarmuka modern menggunakan Jetpack Compose.

## Informasi Project

| Keterangan | Informasi |
|---|---|
| Nama Project | NutriTrack |
| Tema | Kesehatan dan Nutrisi |
| Platform | Android |
| Bahasa Pemrograman | Kotlin |
| UI Framework | Jetpack Compose |
| Database | Firebase Firestore |
| Autentikasi | Firebase Authentication |
| Komunikasi Data | REST API |
| HTTP Client | Retrofit dan OkHttp |
| Backend | Node.js dan Express.js |
| Mata Kuliah | Pengembangan Aplikasi Mobile (PAM) |
| Tahun Pengembangan | 2026 |

## Identitas Mahasiswa

| Keterangan | Informasi |
|---|---|
| Nama | Muhammad Randyano |
| NIM | 20240140271 |
| Mata Kuliah | Pengembangan Aplikasi Mobile (PAM) |
| Universitas | Universitas Muhammadiyah Yogyakarta |

## Teknologi yang Digunakan

### Android Development
- **Kotlin** — Bahasa pemrograman utama aplikasi Android.
- **Jetpack Compose** — Framework untuk membangun antarmuka pengguna.
- **Material 3** — Komponen desain antarmuka aplikasi.
- **Gradle** — Sistem build dan manajemen dependensi.

### Backend dan Komunikasi Data
- **Node.js** — Runtime JavaScript untuk menjalankan backend.
- **Express.js** — Framework backend untuk menyediakan REST API.
- **Retrofit** — Library untuk komunikasi HTTP dari Android.
- **OkHttp** — HTTP client dan interceptor autentikasi.
- **Kotlin Coroutines** — Pengelolaan proses asynchronous.

### Firebase
- **Firebase Authentication** — Mengelola proses login dan registrasi pengguna.
- **Firebase Admin SDK** — Menghubungkan backend dengan layanan Firebase.
- **Firebase Firestore** — Database cloud untuk penyimpanan data aplikasi.

## Fitur Aplikasi

### 1. Autentikasi Pengguna
- Registrasi akun pengguna.
- Login menggunakan email dan password.
- Logout dari aplikasi.
- Sinkronisasi identitas pengguna dengan backend.

### 2. Dashboard Nutrisi
- Menampilkan sapaan pengguna.
- Menampilkan total kalori harian.
- Menampilkan ringkasan protein.
- Menampilkan ringkasan karbohidrat.
- Menampilkan ringkasan lemak.

### 3. Koleksi Makanan
- Melihat daftar makanan yang tersimpan.
- Menambahkan makanan baru.
- Mengedit informasi makanan.
- Menghapus makanan.
- Menampilkan informasi kalori dan kandungan nutrisi.
- Menampilkan keterangan porsi makanan.

### 4. Pencatatan Konsumsi
- Memilih makanan dari koleksi.
- Menentukan jumlah porsi.
- Memilih waktu makan.
- Menentukan tanggal konsumsi.
- Menyimpan konsumsi ke dalam riwayat.

### 5. Riwayat Konsumsi
- Melihat daftar makanan yang telah dikonsumsi.
- Melihat tanggal pencatatan.
- Melihat jumlah porsi.
- Melihat total kalori konsumsi.
- Menghapus catatan riwayat.
- Melakukan filter riwayat berdasarkan tanggal.

### 6. Pengelolaan Data
- Menggunakan REST API untuk proses pengambilan dan pengiriman data.
- Menggunakan Firebase Firestore untuk penyimpanan data cloud.
- Menggunakan identitas Firebase UID untuk mengelompokkan data pengguna.

## Arsitektur Sistem

NutriTrack menggunakan arsitektur komunikasi antara aplikasi Android, backend REST API, dan Firebase.

Alur komunikasi sistem:

1. Pengguna melakukan login melalui aplikasi Android.
2. Firebase Authentication memverifikasi identitas pengguna.
3. Aplikasi memperoleh Firebase ID Token.
4. Token dikirim melalui header Authorization menggunakan Retrofit dan OkHttp.
5. Backend Express melakukan verifikasi token menggunakan Firebase Admin SDK.
6. Backend mengakses data pengguna pada Firebase Firestore.
7. Data dikirim kembali melalui REST API.
8. Aplikasi Android menampilkan hasilnya melalui antarmuka Jetpack Compose.

### Gambaran Arsitektur

```text
+-----------------------------+
|       Android App           |
|      Kotlin / Compose       |
+-----------------------------+
              |
              v
+-----------------------------+
|       Firebase Auth         |
|     Login dan Register      |
+-----------------------------+
              |
              v
+-----------------------------+
|      Retrofit / OkHttp      |
|   Firebase ID Token Header  |
+-----------------------------+
              |
              v
+-----------------------------+
|       Express Backend       |
|       REST API              |
+-----------------------------+
              |
              v
+-----------------------------+
|      Firebase Admin SDK     |
|      Token Verification     |
+-----------------------------+
              |
              v
+-----------------------------+
|       Firestore             |
|       Cloud Database        |
+-----------------------------+
```

## Struktur Folder

Struktur utama repository Android NutriTrack:

```text
0271_NutriTrack/
|
+-- app/
|   |
|   +-- src/
|   |   +-- main/
|   |       |
|   |       +-- java/com/example/nutritrack/
|   |       |   |
|   |       |   +-- data/
|   |       |   |   +-- NutriTrackRepository.kt
|   |       |   |
|   |       |   +-- network/
|   |       |   |   +-- ApiClient.kt
|   |       |   |   +-- NutriTrackApiService.kt
|   |       |   |   +-- NutriTrackModels.kt
|   |       |   |
|   |       |   +-- ui/
|   |       |   |   +-- components/
|   |       |   |   |   +-- AuthScreen.kt
|   |       |   |   |   +-- DashboardHeader.kt
|   |       |   |   |   +-- MakananTabContent.kt
|   |       |   |   |   +-- NutriTrackDialogs.kt
|   |       |   |   |   +-- RiwayatTabContent.kt
|   |       |   |   |
|   |       |   |   +-- theme/
|   |       |   |       +-- Color.kt
|   |       |   |       +-- Theme.kt
|   |       |   |       +-- Type.kt
|   |       |   |
|   |       |   +-- MainActivity.kt
|   |       |
|   |       +-- res/
|   |       +-- AndroidManifest.xml
|   |
|   +-- build.gradle.kts
|
+-- gradle/
+-- build.gradle.kts
+-- gradle.properties
+-- gradlew
+-- gradlew.bat
+-- settings.gradle.kts
+-- README.md
+-- .gitignore
```

## Persyaratan Sistem

Sebelum menjalankan project, pastikan perangkat pengembangan memiliki:

- Android Studio.
- Android SDK sesuai konfigurasi Gradle project.
- JDK yang kompatibel dengan Gradle.
- Kotlin dan plugin Android yang dikonfigurasi dalam project.
- Koneksi internet.
- Akun Firebase.
- Backend NutriTrack yang sudah berjalan.

Perangkat Android yang digunakan untuk menjalankan aplikasi minimal mengikuti konfigurasi `minSdk` pada project.

## Konfigurasi Project

### 1. Clone Repository

```bash
git clone https://github.com/muhammadrandyano/0271_NutrisiTrack.git
```

Masuk ke folder project:

```bash
cd 0271_NutrisiTrack
```

### 2. Buka Project

Buka folder project melalui Android Studio.

Tunggu proses Gradle Sync sampai selesai.

### 3. Konfigurasi Firebase

Tambahkan file `google-services.json` sesuai konfigurasi Firebase project ke dalam folder:

```text
app/google-services.json
```

Pastikan package name aplikasi sesuai dengan konfigurasi Firebase:

```text
com.example.nutritrack
```

Jangan membagikan file credential atau konfigurasi rahasia ke repository publik.

### 4. Konfigurasi Backend

Pastikan backend NutriTrack sudah dijalankan dan dapat diakses oleh perangkat Android.

Sesuaikan alamat base URL pada konfigurasi Retrofit dengan alamat backend yang digunakan.

Untuk emulator Android, alamat backend lokal dapat berbeda dengan alamat yang digunakan oleh perangkat fisik. Gunakan alamat jaringan yang dapat dijangkau oleh perangkat.

## Cara Menjalankan Aplikasi

### Menggunakan Android Studio

1. Buka project NutriTrack di Android Studio.
2. Tunggu Gradle Sync selesai.
3. Pastikan Firebase sudah dikonfigurasi.
4. Pastikan backend aktif dan dapat diakses.
5. Hubungkan perangkat Android atau jalankan emulator.
6. Pilih konfigurasi aplikasi `app`.
7. Klik tombol Run.

### Menggunakan Terminal

Untuk Windows:

```powershell
.\gradlew.bat assembleDebug
```

Untuk Linux atau macOS:

```bash
./gradlew assembleDebug
```

Jika proses berhasil, APK debug akan tersedia di:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Integrasi Firebase

NutriTrack menggunakan Firebase untuk mendukung autentikasi dan penyimpanan data.

### Firebase Authentication

Digunakan untuk:
- Registrasi akun.
- Login pengguna.
- Verifikasi identitas pengguna.
- Pengelolaan sesi autentikasi.

Metode autentikasi yang digunakan adalah Email/Password.

### Firebase Firestore

Firestore digunakan untuk menyimpan data pengguna, makanan kustom, dan riwayat konsumsi.

Gambaran struktur data:

```text
users/
  {uid}/
    custom_foods/
      {foodId}

    riwayat/
      {historyId}
```

Setiap pengguna memiliki ruang penyimpanan data berdasarkan Firebase UID.

Pengelompokan tersebut membantu backend mengakses data berdasarkan identitas pengguna yang telah terverifikasi.

## Integrasi Backend dan API

Aplikasi Android menggunakan Retrofit untuk berkomunikasi dengan backend NutriTrack.

Endpoint yang digunakan berdasarkan implementasi API:

| Method | Endpoint | Keterangan |
|---|---|---|
| POST | `/api/auth/sync` | Sinkronisasi pengguna |
| GET | `/api/makanan` | Mengambil daftar makanan |
| POST | `/api/makanan` | Menambahkan makanan |
| PUT | `/api/makanan/:id` | Memperbarui makanan |
| DELETE | `/api/makanan/:id` | Menghapus makanan |
| GET | `/api/riwayat` | Mengambil riwayat konsumsi |
| POST | `/api/riwayat` | Menambahkan riwayat konsumsi |
| DELETE | `/api/riwayat/:id` | Menghapus riwayat konsumsi |

Endpoint yang membutuhkan autentikasi menggunakan Firebase ID Token pada header Authorization.

Contoh format header:

```http
Authorization: Bearer <FIREBASE_ID_TOKEN>
```

Alamat backend harus disesuaikan dengan konfigurasi lingkungan pengembangan.

## Pengujian Aplikasi

Pengujian dilakukan untuk memastikan fungsi utama NutriTrack dapat berjalan sesuai kebutuhan.

### Pengujian Fungsional

| No. | Fitur | Pengujian |
|---|---|---|
| 1 | Registrasi | Menguji pembuatan akun pengguna |
| 2 | Login | Menguji autentikasi Firebase |
| 3 | Sinkronisasi | Menguji sinkronisasi data pengguna |
| 4 | Tambah makanan | Menguji penyimpanan makanan |
| 5 | Edit makanan | Menguji perubahan data makanan |
| 6 | Hapus makanan | Menguji penghapusan makanan |
| 7 | Catat konsumsi | Menguji penambahan riwayat |
| 8 | Riwayat | Menguji pengambilan catatan konsumsi |
| 9 | Hapus riwayat | Menguji penghapusan catatan |
| 10 | Ringkasan nutrisi | Menguji pembaruan informasi nutrisi |

Pengujian fungsional dilakukan melalui aplikasi Android dan pemeriksaan data pada layanan backend serta Firestore.

### Pengujian Build

Perintah build:

```bash
./gradlew assembleDebug
```

Hasil build terakhir pada 29 Desember 2026:

```text
BUILD SUCCESSFUL
```

Build juga berhasil dijalankan melalui Android Studio.

## Progress Pengembangan

Progress pengembangan NutriTrack diperbarui berdasarkan implementasi dan pengujian yang telah dilakukan sampai 29 Desember 2026.

### 1. Analisis Kebutuhan dan Penyusunan SRS

**Status: Dalam penyelesaian**

Aktivitas:
- Menentukan tujuan dan ruang lingkup aplikasi.
- Mengidentifikasi kebutuhan pengguna.
- Merancang kebutuhan fungsional dan nonfungsional.
- Menentukan kebutuhan autentikasi, pengelolaan makanan, dan riwayat konsumsi.
- Menyusun rancangan sistem sebagai dasar pengembangan.

### 2. Implementasi Autentikasi dan Sinkronisasi Pengguna

**Status: Berhasil diuji**

Aktivitas:
- Mengintegrasikan Firebase Authentication.
- Mengimplementasikan login dan registrasi.
- Menguji autentikasi email dan password.
- Mengintegrasikan sinkronisasi identitas pengguna dengan backend.
- Menggunakan Firebase UID sebagai identitas pengguna.

### 3. Implementasi Penyimpanan Data Makanan

**Status: Berhasil diuji**

Aktivitas:
- Mengimplementasikan penambahan makanan.
- Mengintegrasikan penyimpanan data dengan Firestore melalui backend.
- Mengimplementasikan pengambilan daftar makanan.
- Mengimplementasikan pembaruan data makanan.
- Mengimplementasikan penghapusan makanan.

### 4. Implementasi Pencatatan Konsumsi

**Status: Berhasil diuji**

Aktivitas:
- Menambahkan fitur pencatatan konsumsi makanan.
- Menambahkan informasi jumlah porsi.
- Menambahkan waktu dan tanggal konsumsi.
- Mengintegrasikan penyimpanan riwayat ke Firestore.
- Memperbarui ringkasan setelah pencatatan dilakukan.

### 5. Implementasi Riwayat Konsumsi

**Status: Berhasil diuji**

Aktivitas:
- Menampilkan daftar riwayat konsumsi.
- Menambahkan filter tanggal.
- Menampilkan informasi makanan dan jumlah porsi.
- Menampilkan total kalori.
- Mengimplementasikan penghapusan riwayat.
- Memastikan penghapusan riwayat tidak menghapus koleksi makanan kustom.

### 6. Pengembangan Dashboard dan Antarmuka

**Status: Implementasi dan build berhasil**

Aktivitas:
- Mengembangkan dashboard ringkasan nutrisi.
- Menampilkan informasi total kalori harian.
- Menampilkan protein, karbohidrat, dan lemak.
- Mengembangkan tampilan koleksi makanan.
- Mengembangkan kartu informasi makanan.
- Menyempurnakan dialog tambah dan edit.
- Menambahkan konfirmasi penghapusan makanan.
- Menyesuaikan scrolling daftar makanan.
- Menyempurnakan navigasi antara tab Makanan dan Riwayat.
- Menggunakan kombinasi warna ungu, putih, dan hijau.

### 7. Integrasi dan Pengujian Aplikasi

**Status: Build berhasil**

Aktivitas:
- Mengintegrasikan aplikasi Android dengan REST API.
- Mengintegrasikan Firebase Authentication.
- Mengintegrasikan Firestore melalui backend.
- Menguji alur pengelolaan makanan.
- Menguji pencatatan dan penghapusan riwayat.
- Memeriksa konsistensi tipe data ID.
- Menjalankan proses Gradle Build.

Hasil pengujian build terakhir menunjukkan `BUILD SUCCESSFUL`.

### Ringkasan Progress

| No. | Tahapan | Status |
|---|---|---|
| 1 | Analisis kebutuhan dan SRS | Dalam penyelesaian |
| 2 | Autentikasi Firebase | Berhasil diuji |
| 3 | Sinkronisasi pengguna | Berhasil diuji |
| 4 | CRUD makanan | Berhasil diuji |
| 5 | Pencatatan konsumsi | Berhasil diuji |
| 6 | Riwayat konsumsi | Berhasil diuji |
| 7 | Dashboard nutrisi | Implementasi selesai |
| 8 | Penyempurnaan UI | Implementasi selesai |
| 9 | Integrasi backend dan Firestore | Berhasil diuji |
| 10 | Build aplikasi | Successful |

## Riwayat Pengembangan

Pengembangan aplikasi NutriTrack dilakukan secara bertahap menggunakan Git dan GitHub untuk mencatat perubahan kode serta dokumentasi.

**Repository GitHub:**

https://github.com/muhammadrandyano/0271_NutrisiTrack

**Status per 29 Desember 2026:**
- Branch aktif: `main`.
- Total commit: 34 commits.
- Sinkronisasi repository lokal dan remote berhasil.
- Push ke GitHub berhasil.
- Working tree bersih setelah proses push.

Kategori pengembangan yang telah tercatat meliputi:
- Inisialisasi project Android.
- Konfigurasi Gradle dan dependensi.
- Implementasi autentikasi Firebase.
- Integrasi Retrofit dan OkHttp.
- Implementasi API Service dan model data.
- Implementasi Repository.
- Pengembangan komponen UI.
- Implementasi CRUD makanan.
- Implementasi pencatatan dan riwayat konsumsi.
- Penyempurnaan dashboard dan tema aplikasi.
- Perbaikan konfigurasi keamanan Git.
- Pembaruan dokumentasi.

## Rencana Pengembangan Selanjutnya

Beberapa pengembangan lanjutan yang dapat dilakukan:

1. Menyelesaikan dan memverifikasi seluruh dokumen SRS.
2. Menonaktifkan mode development bypass sebelum deployment.
3. Melakukan pengujian menyeluruh menggunakan UID Firebase asli.
4. Menambahkan pengujian unit dan integrasi untuk alur utama.
5. Menyempurnakan validasi dan penanganan kesalahan.
6. Menyiapkan konfigurasi deployment backend.
7. Menyiapkan aplikasi untuk proses rilis.

Fitur tambahan seperti kalkulasi BMR, pencarian makanan melalui CalorieNinjas, dan pemantauan hidrasi masih termasuk rencana pengembangan dan belum dinyatakan sebagai fitur yang selesai.

## Status Project

**Project Status: In Progress**

NutriTrack telah memiliki implementasi utama berupa autentikasi pengguna, pengelolaan makanan, pencatatan konsumsi, riwayat makanan, dashboard nutrisi, dan integrasi backend dengan Firebase.

Pada 29 Desember 2026, repository telah mencapai 34 commits dan proses build Android berhasil dijalankan dengan status `BUILD SUCCESSFUL`.

Pengembangan selanjutnya difokuskan pada penyelesaian dokumentasi, validasi keamanan konfigurasi, pengujian menyeluruh, dan persiapan deployment aplikasi.

---

**NutriTrack — Pantau Asupanmu, Jaga Nutrisimu.**
