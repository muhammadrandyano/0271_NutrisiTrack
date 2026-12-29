package com.example.nutritrack.network

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface NutriTrackApiService {

    // =========================
    // AUTHENTICATION
    // =========================

    @POST("auth/sync")
    suspend fun syncUser(
        @Body body: UserSyncRequest = UserSyncRequest()
    ): ApiResponse<UserData>


    // =========================
    // MAKANAN - READ
    // =========================

    @GET("makanan")
    suspend fun getMakanan(): ApiResponse<List<MakananItem>>

    @GET("makanan/{id}")
    suspend fun getMakananById(
        @Path("id") id: String
    ): ApiResponse<MakananItem>


    // =========================
    // MAKANAN - CREATE
    // =========================

    @POST("makanan")
    suspend fun createMakanan(
        @Body body: MakananRequest
    ): ApiResponse<MakananItem>


    // =========================
    // MAKANAN - UPDATE
    // =========================

    @PUT("makanan/{id}")
    suspend fun updateMakanan(
        @Path("id") id: String,
        @Body body: MakananRequest
    ): ApiResponse<MakananItem>


    // =========================
    // MAKANAN - DELETE
    // =========================

    @DELETE("makanan/{id}")
    suspend fun deleteMakanan(
        @Path("id") id: String
    ): ApiResponse<Any>


    // =========================
    // RIWAYAT - READ
    // =========================

    @GET("riwayat")
    suspend fun getRiwayat(
        @Query("tanggal") tanggal: String? = null
    ): RiwayatResponse


    // =========================
    // RIWAYAT - CREATE
    // =========================

    @POST("riwayat")
    suspend fun createRiwayat(
        @Body body: RiwayatRequest
    ): ApiResponse<RiwayatItem>


    // =========================
    // RIWAYAT - DELETE
    // =========================

    @DELETE("riwayat/{id}")
    suspend fun deleteRiwayat(
        @Path("id") id: String
    ): ApiResponse<Any>
}