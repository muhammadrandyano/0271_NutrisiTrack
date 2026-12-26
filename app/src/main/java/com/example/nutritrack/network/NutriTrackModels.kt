
package com.example.nutritrack.network

import com.google.gson.annotations.SerializedName

// ==========================================
// GENERAL API RESPONSE
// ==========================================

data class ApiResponse<T>(
    val success: Boolean? = null,
    val status: String? = null,
    val message: String? = null,
    val data: T? = null
)

// ==========================================
// RIWAYAT RESPONSE
// ==========================================

data class RiwayatResponse(
    val success: Boolean? = null,
    val status: String? = null,
    val message: String? = null,
    val data: List<RiwayatItem>? = null,
    val ringkasan: RingkasanGizi? = null
)

// ==========================================
// USER
// ==========================================

data class UserSyncRequest(
    @SerializedName("nama_lengkap")
    val namaLengkap: String? = null
)

data class UserData(
    val id: String? = null,

    @SerializedName("firebase_uid")
    val firebaseUid: String? = null,

    val email: String? = null,

    @SerializedName("nama_lengkap")
    val namaLengkap: String? = null
)

// ==========================================
// MAKANAN
// ==========================================

data class MakananItem(
    val id: String = "",

    @SerializedName("nama_makanan")
    val namaMakanan: String = "",

    val kalori: Double = 0.0,
    val protein: Double? = 0.0,
    val karbohidrat: Double? = 0.0,
    val lemak: Double? = 0.0,

    val porsi: String? = null
)

data class MakananRequest(
    @SerializedName("nama_makanan")
    val namaMakanan: String,

    val kalori: Double,
    val protein: Double = 0.0,
    val karbohidrat: Double = 0.0,
    val lemak: Double = 0.0,
    val porsi: String? = null
)

// ==========================================
// RIWAYAT MAKAN
// ==========================================

data class RiwayatRequest(
    @SerializedName("makanan_id")
    val makananId: String,

    @SerializedName("jumlah_porsi")
    val jumlahPorsi: Double = 1.0,

    @SerializedName("waktu_makan")
    val waktuMakan: String? = null,

    val tanggal: String? = null
)

data class RiwayatItem(
    val id: String = "",

    @SerializedName("makanan_id")
    val makananId: String? = null,

    @SerializedName("nama_makanan")
    val namaMakanan: String? = null,

    @SerializedName("jumlah_porsi")
    val jumlahPorsi: Double? = 1.0,

    @SerializedName("waktu_makan")
    val waktuMakan: String? = null,

    val tanggal: String? = null,

    @SerializedName("total_kalori")
    val totalKalori: Double? = 0.0,

    @SerializedName("total_protein")
    val totalProtein: Double? = 0.0,

    @SerializedName("total_karbohidrat")
    val totalKarbohidrat: Double? = 0.0,

    @SerializedName("total_lemak")
    val totalLemak: Double? = 0.0
)

// ==========================================
// RINGKASAN GIZI
// ==========================================

data class RingkasanGizi(
    @SerializedName("total_kalori")
    val totalKalori: Double? = 0.0,

    @SerializedName("total_protein")
    val totalProtein: Double? = 0.0,

    @SerializedName("total_karbohidrat")
    val totalKarbohidrat: Double? = 0.0,

    @SerializedName("total_lemak")
    val totalLemak: Double? = 0.0
)
