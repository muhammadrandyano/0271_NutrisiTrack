# NutriTrack
Aplikasi Pemantau Kalori & Nutrisi Harian Berbasis Android

## Deskripsi Project

NutriTrack merupakan aplikasi mobile berbasis Android yang dirancang untuk membantu pengguna memantau asupan kalori, nutrisi, dan hidrasi harian secara praktis.

Aplikasi ini menyediakan fitur kalkulasi BMR (untuk target kalori harian), pencarian makanan yang terintegrasi dengan Third-Party API (CalorieNinjas), serta fitur CRUD (Create, Read, Update, Delete) data makanan kustom yang dikelola oleh Admin melalui Cloud Database (Firebase Firestore). Data profil dan catatan harian pengguna disimpan secara lokal menggunakan DataStore (tanpa Room Database). Aplikasi ini dirancang untuk di-build dan di-deploy sebagai aplikasi Android siap pakai.

Aplikasi ini dikembangkan menggunakan Kotlin dan Jetpack Compose sebagai project akhir mata kuliah Pengembangan Aplikasi Mobile (PAM) 2026.

## Informasi Project

| Keterangan | Informasi |
| :--- | :--- |
| **Nama Project** | NutriTrack |
| **Tema** | Kesehatan |
| **Lingkup** | Pemantauan Kalori, Nutrisi, dan Hidrasi |
| **Platform** | Android |
| **Bahasa Pemrograman** | Kotlin |
| **UI Framework** | Jetpack Compose |
| **Arsitektur** | MVVM (Model-View-ViewModel) |
| **Database & Auth** | Firebase Firestore & Firebase Authentication (Cloud) |
| **Local Storage** | DataStore / SharedPreferences (Tanpa Room DB) |
| **Third-Party API** | CalorieNinjas API |

## Identitas Mahasiswa

| Keterangan | Informasi |
| :--- | :--- |
| **Nama** | Muhammad Randyano |
| **NIM** | 20240140271 |
| **Mata Kuliah** | Pengembangan Aplikasi Mobile (PAM) |

## Teknologi yang Direncanakan

*   **Kotlin** — Bahasa pemrograman aplikasi Android.
*   **Jetpack Compose** — Pengembangan antarmuka aplikasi (UI/UX) modern.
*   **MVVM & Navigation Compose** — Arsitektur dan navigasi aplikasi.
*   **Firebase (Firestore & Auth)** — Komunikasi, penyimpanan data cloud, dan autentikasi role (Admin/User).
*   **CalorieNinjas REST API** — Pengambilan data gizi makanan secara real-time.
*   **Retrofit & OkHttp** — Library untuk melakukan HTTP Request ke API.
*   **DataStore** — Penyimpanan preferensi lokal dan profil pengguna.
*   **Deployment Tools** — ProGuard/R8 & Keystore Signing untuk merilis APK.

Seluruh teknologi tersebut masih dalam tahap perencanaan dan akan diimplementasikan selama proses pengembangan.

## Fitur Utama yang Direncanakan

### Admin

*   Melakukan login ke dashboard khusus Admin.
*   Mengelola (Create, Read, Update, Delete) data Makanan Kustom yang tidak ada di API.
*   Menyimpan data Makanan Kustom ke Firebase Firestore agar bisa diakses oleh semua User.

### User

*   Melakukan registrasi dan login.
*   Mengisi profil (usia, berat, tinggi, gender) untuk kalkulasi BMR.
*   Melihat Dashboard Kalori & Hidrasi (Progress Bar).
*   Mencari makanan (menggabungkan hasil dari CalorieNinjas API dan Firebase Firestore).
*   Menambahkan makanan ke catatan harian.
*   Mencatat asupan air minum harian (+250ml).
*   Melihat riwayat aktivitas harian.

Seluruh fitur di atas merupakan rencana pengembangan dan belum diimplementasikan.

## Progress Pengembangan

### Penyusunan Software Requirements Specification (SRS)

**Status: In Progress**

Pada tahap ini dilakukan analisis kebutuhan dan penyusunan dokumen Software Requirements Specification (SRS) sebagai dasar perancangan dan pengembangan aplikasi NutriTrack.

Dokumen SRS dirancang mencakup:

1.  **Introduction** — Tujuan dan ruang lingkup aplikasi.
2.  **Overall Description** — Gambaran umum sistem, fitur, dan pengguna.
3.  **System Features** — Kebutuhan fungsional (Autentikasi, CRUD Admin, Tracking User).
4.  **External Interface Requirements** — Kebutuhan antarmuka, API, dan Firebase.
5.  **Other Nonfunctional Requirements** — Performa, keamanan, dan kualitas aplikasi.
6.  **Other Requirements** — Kebutuhan penyimpanan (tanpa Room) dan Deployment.
7.  **Appendix A: Glossary** — Istilah dalam dokumen.
8.  **Appendix B: Analysis Models** — Use Case Diagram, Flow Diagram, ERD, RAT, dan Arsitektur.
9.  **Appendix C: Issues List** — Catatan isu dan keputusan pengembangan.

Berikut salinan yang sudah dirapikan dari dokumen **Progress Pengembangan** Anda:

---

## Progress Pengembangan

### 1. Penyusunan Software Requirements Specification (SRS)

**Periode:** Tahap perencanaan
**Status:** In Progress

Pada tahap ini dilakukan analisis kebutuhan dan penyusunan dokumen Software Requirements Specification (SRS) sebagai dasar perancangan dan pengembangan aplikasi NutriTrack.

Ruang lingkup kebutuhan yang direncanakan meliputi:

1. Identifikasi tujuan dan ruang lingkup aplikasi pemantauan kalori, nutrisi, dan hidrasi.
2. Identifikasi jenis pengguna serta kebutuhan autentikasi.
3. Analisis kebutuhan profil pengguna dan perhitungan BMR untuk menentukan target kalori.
4. Analisis kebutuhan pencarian makanan melalui CalorieNinjas API.
5. Analisis kebutuhan pengelolaan makanan kustom.
6. Analisis kebutuhan pencatatan makanan, hidrasi harian, dashboard, dan riwayat aktivitas.

**Hasil:** Kebutuhan utama aplikasi telah dirumuskan sebagai acuan pengembangan. Penyelesaian dokumen SRS secara keseluruhan masih perlu dituntaskan dan diverifikasi.

---

### 2. Implementasi Autentikasi dan Sinkronisasi Pengguna

**Periode:** Hingga 24 Desember 2026
**Status:** Pengujian berhasil; finalisasi konfigurasi masih diperlukan

Tahap ini berfokus pada pengujian proses autentikasi pengguna dan sinkronisasi identitas akun dengan layanan penyimpanan aplikasi.

**Aktivitas yang Dilakukan:**

1. Mengintegrasikan proses login menggunakan Firebase Authentication.
2. Menguji proses login menggunakan akun pengguna.
3. Menguji sinkronisasi data pengguna setelah proses autentikasi.
4. Memeriksa penggunaan identitas pengguna dalam alur penyimpanan dan pengambilan data aplikasi.

**Hasil Pengembangan:**

Proses login Firebase dan sinkronisasi pengguna telah berhasil diuji. Sebelum finalisasi, konfigurasi `USE_DEV_BYPASS` masih perlu dinonaktifkan dan alur aplikasi perlu diverifikasi menggunakan UID Firebase asli agar pengujian tidak bergantung pada mode pengembangan.

---

### 3. Implementasi Pencatatan Makanan dan Penyimpanan Data

**Periode:** Hingga 24 Desember 2026
**Status:** Pengujian berhasil

Tahap ini berfokus pada proses penambahan makanan serta penyimpanan data makanan ke layanan database yang digunakan aplikasi.

**Aktivitas yang Dilakukan:**

1. Menguji proses penambahan makanan melalui aplikasi.
2. Menguji penyimpanan data makanan ke Firebase Firestore.
3. Memeriksa hasil penyimpanan agar data yang ditambahkan dapat digunakan dalam alur pencatatan makanan.
4. Memastikan data makanan kustom tidak ikut terhapus ketika riwayat makanan pengguna dihapus.

**Hasil Pengembangan:**

Proses penambahan makanan dan penyimpanan data ke Firestore berhasil diuji. Data `custom_food` juga dipastikan tetap tersimpan setelah proses penghapusan riwayat makanan pengguna.

---

### 4. Implementasi Pengelolaan Riwayat Makanan

**Periode:** Hingga 24 Desember 2026
**Status:** Pengujian berhasil

Tahap ini berfokus pada pengelolaan catatan makanan harian pengguna, terutama proses penambahan dan penghapusan riwayat.

**Aktivitas yang Dilakukan:**

1. Menguji penambahan makanan ke dalam catatan atau riwayat harian.
2. Menguji proses penghapusan riwayat makanan.
3. Memeriksa agar penghapusan riwayat pengguna tidak menghapus data makanan kustom.
4. Menguji pemuatan ulang ringkasan setelah perubahan data dilakukan.

**Hasil Pengembangan:**

Penambahan dan penghapusan riwayat makanan berhasil diuji. Ringkasan aplikasi juga berhasil diperbarui setelah perubahan data. Data `custom_food` tetap tersimpan dan tidak terpengaruh oleh penghapusan riwayat.

---

### 5. Pengujian Integrasi dan Validasi Data

**Periode:** 24 Desember 2026
**Status:** Pengujian dasar berhasil; validasi akhir masih diperlukan

Tahap ini berfokus pada pemeriksaan alur integrasi autentikasi, penyimpanan makanan, riwayat, dan ringkasan aplikasi.

**Aktivitas yang Dilakukan:**

1. Menguji login menggunakan Firebase Authentication.
2. Memeriksa sinkronisasi data pengguna.
3. Menguji penambahan makanan dan penyimpanan ke Firestore.
4. Menguji pencatatan serta penghapusan riwayat makanan.
5. Memeriksa pembaruan ringkasan setelah data berubah.
6. Memastikan data `custom_food` tetap tersedia setelah penghapusan riwayat.

**Hasil Pengembangan:**

Pengujian alur utama tersebut berhasil dilakukan. Pekerjaan lanjutan adalah menonaktifkan `USE_DEV_BYPASS`, menggunakan UID Firebase asli, dan mengulangi pengujian untuk memvalidasi alur autentikasi serta kepemilikan data dalam konfigurasi final.

---

### Ringkasan Progress

| No. | Tahapan Pengembangan | Periode | Status |
| :--- | :--- | :--- | :--- |
| 1 | Analisis kebutuhan dan penyusunan SRS | Tahap perencanaan | In Progress |
| 2 | Implementasi autentikasi dan sinkronisasi pengguna | Hingga 24 Desember 2026 | Pengujian berhasil |
| 3 | Implementasi pencatatan makanan dan penyimpanan data | Hingga 24 Desember 2026 | Pengujian berhasil |
| 4 | Implementasi pengelolaan riwayat makanan | Hingga 24 Desember 2026 | Pengujian berhasil |
| 5 | Pengujian integrasi dan validasi data | 24 Desember 2026 | Validasi akhir diperlukan |
| 6 | Finalisasi konfigurasi dan pengujian menyeluruh | Tahap berikutnya | In Progress |

*Status akan diperbarui berdasarkan implementasi dan hasil pengujian pada repository NutriTrack.*

---

Dokumen di atas sudah disalin ulang dengan format yang konsisten dan rapi. Jika Anda ingin versi dalam format lain (misalnya tabel Markdown terpisah, HTML, atau siap tempel ke Word/Notion), beri tahu saya.

## Dokumentasi

Dokumentasi project NutriTrack akan mencakup dokumen Software Requirements Specification (SRS), rancangan sistem, ERD, Use Case Diagram, Flow Diagram per fitur, desain antarmuka, serta dokumentasi implementasi dan pengujian aplikasi.

## Status Project

**Project Status: In Progress**

Pengembangan NutriTrack dilakukan secara bertahap sesuai dengan pedoman Project Akhir PAM 2026. Setiap perkembangan akan dicatat melalui commit dan pembaruan README pada repository GitHub.

## Riwayat Commit (30 Commits)

1. docs: add README.md
2. docs: add root README.md
3. feat: tambah izin internet dan konfigurasi MainActivity di manifest
4. tambah komponen AuthScreen dengan form login dan registrasi
5. tambah komponen MakananTabContent dengan daftar makanan, aksi catat, dan hapus
6. tambah dialog TambahMakananDialog dan CatatRiwayatDialog untuk input makanan dan riwayat konsumsi
7. tambah komponen RiwayatTabContent dengan filter tanggal, ringkasan gizi, dan daftar riwayat konsumsi
8. tambah palet warna Material 3 (Purple, PurpleGrey, Pink) untuk tema NutriTrack
9. tambah NutriTrackTheme dengan dukungan mode gelap dan dynamic color Android 12+
10. tambah definisi tipografi Material 3 (bodyLarge) untuk tema NutriTrack
11. tambah MainActivity dengan alur autentikasi, navigasi tab Makanan/Riwayat, dan dialog tambah/catat
12. tambah ExampleInstrumentedTest untuk memverifikasi package name aplikasi
13. tambah ExampleUnitTest untuk verifikasi operasi penjumlahan sederhana
14. atur konfigurasi plugin root (Android, Kotlin Compose, Google Services) di build.gradle.kts
15. atur konfigurasi modul app dengan compileSdk 37, minSdk 24, dan dependensi Compose, Firebase, Retrofit, serta Coroutines
16. tambah NutriTrackRepository dengan autentikasi Firebase dan operasi CRUD makanan/riwayat
17. tambah ApiClient dengan Retrofit, OkHttp, interceptor token Firebase, dan logging
18. tambah interface NutriTrackApiService dengan endpoint auth/sync, CRUD makanan, dan riwayat
19. tambah model data API (ApiResponse, UserData, MakananItem, RiwayatItem, RingkasanGizi) dengan anotasi SerializedName
20. tambah konfigurasi build settings.gradle.kts dan project repositories
21. tambah gradle wrapper dan skrip gradlew untuk build automation
22. tambah file properti gradle dan gitignore project
23. tambah konfigurasi firebase google-services.json
24. tambah file resource drawable, mipmap, dan values aplikasi
25. tambah aturan keep rules untuk R8 dan ProGuard
26. tambah dan perbarui implementasi ApiClient dengan autentikasi token
27. tambah dan perbarui endpoint NutriTrackApiService
28. perbarui NutriTrackRepository dengan penanganan tipe ID string
29. perbarui komponen UI MakananTabContent dan Dialogs
30. perbarui MainActivity dan dokumentasi 30 commit dalam README.md

