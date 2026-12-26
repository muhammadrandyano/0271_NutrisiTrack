
package com.example.nutritrack.network

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface NutriTrackApiService {

    @POST("auth/sync")
    suspend fun syncUser(
        @Body body: UserSyncRequest = UserSyncRequest()
    ): ApiResponse<UserData>

    @GET("makanan")
    suspend fun getMakanan(): ApiResponse<List<MakananItem>>

    @POST("makanan")
    suspend fun createMakanan(
        @Body body: MakananRequest
    ): ApiResponse<MakananItem>

    @PUT("makanan/{id}")
    suspend fun updateMakanan(
        @Path("id") id: String,
        @Body body: MakananRequest
    ): ApiResponse<MakananItem>

    @DELETE("makanan/{id}")
    suspend fun deleteMakanan(
        @Path("id") id: String
    ): ApiResponse<Any>

    @GET("riwayat")
    suspend fun getRiwayat(
        @Query("tanggal") tanggal: String? = null
    ): RiwayatResponse

    @POST("riwayat")
    suspend fun createRiwayat(
        @Body body: RiwayatRequest
    ): ApiResponse<RiwayatItem>

    @DELETE("riwayat/{id}")
    suspend fun deleteRiwayat(
        @Path("id") id: String
    ): ApiResponse<Any>
}
