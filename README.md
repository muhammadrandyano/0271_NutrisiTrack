

# NutriTrack
### Aplikasi Pemantau Kalori dan Nutrisi Harian Berbasis Android

## Deskripsi Project

NutriTrack merupakan aplikasi mobile berbasis Android yang dikembangkan untuk membantu pengguna memantau asupan kalori dan nutrisi harian melalui pencatatan makanan yang dikonsumsi.

Aplikasi menyediakan fitur autentikasi pengguna, pengelolaan koleksi makanan, pencatatan konsumsi makanan, serta pemantauan riwayat konsumsi berdasarkan tanggal.

NutriTrack dikembangkan menggunakan Kotlin dan Jetpack Compose. Aplikasi terintegrasi dengan Firebase Authentication untuk autentikasi pengguna dan REST API sebagai penghubung dengan backend Node.js serta Firebase Firestore sebagai penyimpanan data.

## Tujuan Pengembangan

1. Membantu pengguna mencatat makanan yang dikonsumsi setiap hari.
2. Mempermudah pengelolaan data makanan melalui fitur CRUD.
3. Menyediakan informasi kalori, protein, karbohidrat, dan lemak.
4. Menyediakan riwayat konsumsi berdasarkan tanggal.
5. Menampilkan ringkasan nutrisi harian melalui dashboard.
6. Menerapkan integrasi Android dengan REST API dan Firebase.
7. Mengembangkan aplikasi dengan antarmuka modern dan mudah digunakan.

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
| Kelas | D |
| Universitas | Universitas Muhammadiyah Yogyakarta |
| Mata Kuliah | Pengembangan Aplikasi Mobile (PAM) |

## Teknologi yang Digunakan

### Android Development
- **Kotlin** — Bahasa pemrograman utama aplikasi.
- **Jetpack Compose** — Framework antarmuka pengguna.
- **Material 3** — Komponen desain antarmuka.
- **Gradle** — Sistem build dan manajemen dependensi.
- **Kotlin Coroutines** — Pengelolaan proses asynchronous.

### Backend dan Komunikasi Data
- **Node.js** — Runtime JavaScript.
- **Express.js** — Framework REST API.
- **Retrofit** — Library komunikasi HTTP Android.
- **OkHttp** — HTTP client dan interceptor autentikasi.

### Firebase
- **Firebase Authentication** — Autentikasi email dan password.
- **Firebase Admin SDK** — Verifikasi identitas pengguna pada backend.
- **Firebase Firestore** — Penyimpanan data cloud.

## Fitur Aplikasi

### 1. Autentikasi Pengguna
- Registrasi akun.
- Login menggunakan email dan password.
- Logout.
- Sinkronisasi identitas pengguna dengan backend.

### 2. Dashboard Nutrisi
- Menampilkan sapaan pengguna.
- Menampilkan total kalori harian.
- Menampilkan ringkasan protein.
- Menampilkan ringkasan karbohidrat.
- Menampilkan ringkasan lemak.

### 3. Koleksi Makanan
- Melihat daftar makanan tersimpan.
- Menambahkan makanan baru.
- Mengedit informasi makanan.
- Menghapus makanan.
- Menampilkan kandungan nutrisi.
- Menampilkan keterangan porsi.

### 4. Pencatatan Konsumsi
- Memilih makanan dari koleksi.
- Menentukan jumlah porsi.
- Memilih waktu makan.
- Menentukan tanggal konsumsi.
- Menyimpan konsumsi ke dalam riwayat.

### 5. Riwayat Konsumsi
- Melihat daftar makanan yang dikonsumsi.
- Melihat tanggal pencatatan.
- Melihat jumlah porsi.
- Melihat total kalori dan ringkasan nutrisi.
- Memfilter riwayat berdasarkan tanggal.
- Menghapus catatan riwayat.

### 6. Pengelolaan Data
- Menggunakan REST API untuk mengambil dan mengirim data.
- Menggunakan Firestore sebagai penyimpanan cloud.
- Mengelompokkan data berdasarkan Firebase UID.
- Memastikan pengguna hanya mengakses data miliknya.

## Arsitektur Sistem

NutriTrack menggunakan arsitektur komunikasi antara aplikasi Android, Firebase Authentication, backend REST API, dan Firebase Firestore.

Alur komunikasi:

1. Pengguna melakukan login melalui aplikasi Android.
2. Firebase Authentication memverifikasi identitas pengguna.
3. Aplikasi memperoleh Firebase ID Token.
4. Token dikirim melalui header Authorization menggunakan Retrofit dan OkHttp.
5. Backend Express memverifikasi token menggunakan Firebase Admin SDK.
6. Backend mengakses data pengguna pada Firebase Firestore.
7. Data dikirim kembali melalui REST API.
8. Aplikasi menampilkan hasil melalui Jetpack Compose.

### Gambaran Arsitektur

```text
+-----------------------------+
|         Android App         |
|       Kotlin / Compose      |
+-----------------------------+
              |
              v
+-----------------------------+
|        Firebase Auth        |
|       Login / Register      |
+-----------------------------+
              |
              v
+-----------------------------+
|       Retrofit / OkHttp     |
|      Firebase ID Token      |
+-----------------------------+
              |
              v
+-----------------------------+
|       Express Backend       |
|          REST API           |
+-----------------------------+
              |
              v
+-----------------------------+
|       Firebase Admin SDK    |
|       Token Verification    |
+-----------------------------+
              |
              v
+-----------------------------+
|         Firestore           |
|        Cloud Database       |
+-----------------------------+
```

## Struktur Folder

Struktur utama repository Android NutriTrack:

```text
0271_NutriTrack/
|
+-- app/
|   +-- src/
|   |   +-- main/
|   |       +-- java/com/example/nutritrack/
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

- Android Studio.
- Android SDK sesuai konfigurasi project.
- JDK yang kompatibel dengan Gradle.
- Koneksi internet.
- Akun dan project Firebase.
- Backend NutriTrack yang aktif.
- Perangkat Android atau emulator yang memenuhi `minSdk` project.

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

1. Buka folder project melalui Android Studio.
2. Tunggu proses Gradle Sync selesai.
3. Pastikan dependensi berhasil dimuat.

### 3. Konfigurasi Firebase

Tambahkan file `google-services.json` ke:

```text
app/google-services.json
```

Pastikan package name sesuai:

```text
com.example.nutritrack
```

Aktifkan metode autentikasi Email/Password pada Firebase Authentication.

Jangan mengunggah file konfigurasi atau credential rahasia ke repository publik.

### 4. Konfigurasi Backend

Pastikan backend NutriTrack telah dijalankan dan dapat diakses oleh perangkat Android.

Sesuaikan `BASE_URL` pada konfigurasi Retrofit dengan alamat backend yang digunakan.

Untuk perangkat Android fisik, gunakan alamat IP laptop yang berada pada jaringan yang dapat dijangkau oleh HP.

## Cara Menjalankan Aplikasi

### Menggunakan Android Studio

1. Buka project NutriTrack.
2. Tunggu Gradle Sync selesai.
3. Pastikan Firebase telah dikonfigurasi.
4. Jalankan backend.
5. Hubungkan perangkat Android atau emulator.
6. Pilih konfigurasi aplikasi `app`.
7. Tekan tombol Run.

### Menggunakan Terminal Windows

```powershell
.\gradlew.bat assembleDebug
```

Jika build berhasil, APK debug tersedia di:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Integrasi Firebase

### Firebase Authentication

Digunakan untuk:

- Registrasi akun.
- Login pengguna.
- Verifikasi identitas.
- Pengelolaan sesi autentikasi.

Metode autentikasi yang digunakan adalah Email/Password.

### Firebase Firestore

Firestore digunakan untuk menyimpan profil pengguna, makanan kustom, dan riwayat konsumsi.

Struktur data:

```text
users/
  {uid}/
    custom_foods/
      {foodId}

    riwayat/
      {historyId}
```

Setiap pengguna memiliki ruang penyimpanan berdasarkan Firebase UID. Backend menggunakan UID dari token yang telah diverifikasi untuk menentukan kepemilikan data.

## Integrasi Backend dan API

Repository backend:

https://github.com/muhammadrandyano/0271_API_NutriTrack

Aplikasi Android menggunakan Retrofit untuk berkomunikasi dengan backend NutriTrack.

| Method | Endpoint | Keterangan |
|---|---|---|
| POST | `/api/auth/sync` | Sinkronisasi pengguna |
| GET | `/api/makanan` | Mengambil daftar makanan |
| POST | `/api/makanan` | Menambahkan makanan |
| PUT | `/api/makanan/:id` | Memperbarui makanan |
| DELETE | `/api/makanan/:id` | Menghapus makanan |
| GET | `/api/riwayat` | Mengambil riwayat konsumsi |
| POST | `/api/riwayat` | Menambahkan riwayat |
| DELETE | `/api/riwayat/:id` | Menghapus riwayat |

Endpoint privat membutuhkan Firebase ID Token melalui header:

```http
Authorization: Bearer <FIREBASE_ID_TOKEN>
```

## Pengujian Aplikasi

Pengujian dilakukan untuk memastikan fitur utama berjalan sesuai kebutuhan.

| No. | Fitur | Hasil Pengujian |
|---|---|---|
| 1 | Registrasi | Berhasil diuji |
| 2 | Login | Berhasil diuji |
| 3 | Sinkronisasi pengguna | Berhasil diuji |
| 4 | Tambah makanan | Berhasil diuji |
| 5 | Edit makanan | Berhasil diuji |
| 6 | Hapus makanan | Berhasil diuji |
| 7 | Catat konsumsi | Berhasil diuji |
| 8 | Riwayat konsumsi | Berhasil diuji |
| 9 | Filter tanggal | Berhasil diuji |
| 10 | Hapus riwayat | Berhasil diuji |
| 11 | Ringkasan nutrisi | Berhasil diuji |

Pengujian dilakukan melalui aplikasi Android pada perangkat fisik, serta pemeriksaan data pada backend dan Firestore.

### Pengujian Build

Perintah build:

```powershell
.\gradlew.bat assembleDebug
```

Hasil build yang telah diperoleh:

```text
BUILD SUCCESSFUL
```

## Progress Pengembangan

### 1. Analisis Kebutuhan dan Perancangan
**Status: Selesai**

- Menentukan tujuan dan ruang lingkup aplikasi.
- Mengidentifikasi kebutuhan pengguna.
- Menyusun kebutuhan fungsional dan nonfungsional.
- Merancang alur aplikasi dan struktur data.

### 2. Implementasi Autentikasi
**Status: Berhasil diuji**

- Integrasi Firebase Authentication.
- Implementasi login dan registrasi.
- Implementasi logout.
- Sinkronisasi identitas pengguna dengan backend.

### 3. Implementasi Pengelolaan Makanan
**Status: Berhasil diuji**

- Menambahkan makanan.
- Menampilkan koleksi makanan.
- Mengedit makanan.
- Menghapus makanan.
- Menampilkan informasi nutrisi.

### 4. Implementasi Pencatatan Konsumsi
**Status: Berhasil diuji**

- Memilih makanan.
- Mengatur jumlah porsi.
- Menentukan waktu dan tanggal konsumsi.
- Menyimpan data konsumsi ke Firestore melalui backend.

### 5. Implementasi Riwayat Konsumsi
**Status: Berhasil diuji**

- Menampilkan riwayat konsumsi.
- Memfilter berdasarkan tanggal.
- Menampilkan ringkasan nutrisi.
- Menghapus catatan riwayat.
- Memastikan penghapusan riwayat tidak menghapus koleksi makanan.

### 6. Pengembangan Dashboard dan Antarmuka
**Status: Implementasi selesai**

- Dashboard kalori harian.
- Ringkasan protein, karbohidrat, dan lemak.
- Kartu koleksi makanan.
- Dialog tambah dan edit.
- Konfirmasi penghapusan.
- Navigasi tab Makanan dan Riwayat.
- Penyempurnaan scrolling dan tampilan aplikasi.

### 7. Integrasi dan Pengujian
**Status: Berhasil diuji**

- Integrasi Android dengan REST API.
- Integrasi Firebase Authentication.
- Integrasi Firestore melalui backend.
- Pengujian CRUD makanan.
- Pengujian pencatatan dan penghapusan riwayat.
- Pengujian aplikasi pada perangkat Android.
- Pengujian build Android.

### Ringkasan Progress

| No. | Tahapan | Status |
|---|---|---|
| 1 | Analisis kebutuhan dan perancangan | Selesai |
| 2 | Autentikasi Firebase | Berhasil diuji |
| 3 | Sinkronisasi pengguna | Berhasil diuji |
| 4 | CRUD makanan | Berhasil diuji |
| 5 | Pencatatan konsumsi | Berhasil diuji |
| 6 | Riwayat konsumsi | Berhasil diuji |
| 7 | Dashboard nutrisi | Selesai |
| 8 | Penyempurnaan UI | Selesai |
| 9 | Integrasi backend dan Firestore | Berhasil diuji |
| 10 | Build aplikasi | Berhasil |

## Riwayat Pengembangan

Pengembangan NutriTrack menggunakan Git dan GitHub untuk mencatat perubahan kode dan dokumentasi.

**Repository Frontend:**

https://github.com/muhammadrandyano/0271_NutrisiTrack

**Repository Backend:**

https://github.com/muhammadrandyano/0271_API_NutriTrack

Status repository frontend berdasarkan pemeriksaan terakhir:

- Branch: `main`.
- Total commit: 34.
- Sinkronisasi repository lokal dan remote berhasil.
- Push ke GitHub berhasil.
- Working tree bersih setelah proses push terakhir.

Status repository backend berdasarkan pemeriksaan terakhir:

- Branch: `main`.
- Total commit: 22.
- Push ke GitHub berhasil.
- Working tree bersih setelah perbaikan sinkronisasi pengguna.

## Rencana Pengembangan Selanjutnya

Pengembangan lanjutan yang dapat dilakukan:

1. Menyiapkan konfigurasi deployment backend.
2. Melakukan pengujian keamanan dan autentikasi pada lingkungan produksi.
3. Menyiapkan signing APK untuk distribusi.
4. Melakukan pengujian akhir pada berbagai perangkat Android.
5. Mengembangkan fitur tambahan seperti kalkulasi BMR, pencarian makanan eksternal, dan pemantauan hidrasi.

Fitur tambahan tersebut merupakan rencana pengembangan dan belum dinyatakan sebagai fitur yang telah diimplementasikan.

## Status Project

**Project Status: Core Features Completed — Finalization Stage**

NutriTrack telah memiliki implementasi utama berupa autentikasi pengguna, pengelolaan makanan, pencatatan konsumsi, riwayat makanan, dashboard nutrisi, serta integrasi backend dengan Firebase Firestore.

Fitur utama telah diuji melalui aplikasi Android dan backend. Proses build Android juga telah berhasil dijalankan.

Tahap berikutnya difokuskan pada pemeriksaan akhir, pembuatan APK release, dan persiapan distribusi aplikasi.

---

**NutriTrack — Pantau Asupanmu, Jaga Nutrisimu.**

