
package com.example.nutritrack.data

import com.example.nutritrack.network.ApiClient
import com.example.nutritrack.network.MakananItem
import com.example.nutritrack.network.MakananRequest
import com.example.nutritrack.network.RiwayatRequest
import com.example.nutritrack.network.RiwayatResponse
import com.example.nutritrack.network.UserData
import com.example.nutritrack.network.UserSyncRequest
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await

class NutriTrackRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {
    private val api = ApiClient.apiService

    fun currentUserEmail(): String? = auth.currentUser?.email

    suspend fun login(
        email: String,
        password: String
    ): Result<UserData?> = runCatching {
        auth.signInWithEmailAndPassword(email.trim(), password).await()

        val nama = auth.currentUser?.displayName
            ?: email.substringBefore("@")

        val res = api.syncUser(UserSyncRequest(namaLengkap = nama))

        if (res.success == false || res.status == "error") {
            error(res.message ?: "Gagal sinkronisasi user")
        }

        res.data
    }

    suspend fun register(
        email: String,
        password: String,
        namaLengkap: String
    ): Result<UserData?> = runCatching {
        auth.createUserWithEmailAndPassword(email.trim(), password).await()

        val nama = namaLengkap.trim()
            .ifBlank { email.substringBefore("@") }

        val res = api.syncUser(UserSyncRequest(namaLengkap = nama))

        if (res.success == false || res.status == "error") {
            error(res.message ?: "Gagal sinkronisasi user baru")
        }

        res.data
    }

    suspend fun syncCurrentUser(): Result<UserData?> = runCatching {
        val user = auth.currentUser ?: error("Belum login")

        val nama = user.displayName
            ?: user.email?.substringBefore("@")

        val res = api.syncUser(UserSyncRequest(namaLengkap = nama))

        if (res.success == false || res.status == "error") {
            error(res.message ?: "Gagal sinkronisasi user")
        }

        res.data
    }

    fun logout() {
        auth.signOut()
    }

    suspend fun getMakanan(): Result<List<MakananItem>> = runCatching {
        val res = api.getMakanan()

        if (res.success == false || res.status == "error") {
            error(res.message ?: "Gagal memuat makanan")
        }

        res.data.orEmpty()
    }

    suspend fun tambahMakanan(
        request: MakananRequest
    ): Result<MakananItem?> = runCatching {
        val res = api.createMakanan(request)

        if (res.success == false || res.status == "error") {
            error(res.message ?: "Gagal menambah makanan")
        }

        res.data
    }

    // UPDATE MAKANAN
    suspend fun updateMakanan(
        id: String,
        request: MakananRequest
    ): Result<Unit> = runCatching {
        val res = api.updateMakanan(id, request)

        if (res.success == false || res.status == "error") {
            error(res.message ?: "Gagal memperbarui makanan")
        }
    }

    suspend fun hapusMakanan(id: String): Result<Unit> = runCatching {
        val res = api.deleteMakanan(id)

        if (res.success == false || res.status == "error") {
            error(res.message ?: "Gagal menghapus makanan")
        }
    }

    suspend fun getRiwayat(
        tanggal: String? = null
    ): Result<RiwayatResponse> = runCatching {
        val res = api.getRiwayat(tanggal)

        if (res.success == false || res.status == "error") {
            error(res.message ?: "Gagal memuat riwayat")
        }

        res
    }

    suspend fun tambahRiwayat(
        request: RiwayatRequest
    ): Result<Unit> = runCatching {
        val res = api.createRiwayat(request)

        if (res.success == false || res.status == "error") {
            error(res.message ?: "Gagal mencatat riwayat")
        }
    }

    suspend fun hapusRiwayat(id: String): Result<Unit> = runCatching {
        val res = api.deleteRiwayat(id)

        if (res.success == false || res.status == "error") {
            error(res.message ?: "Gagal menghapus riwayat")
        }
    }
}
