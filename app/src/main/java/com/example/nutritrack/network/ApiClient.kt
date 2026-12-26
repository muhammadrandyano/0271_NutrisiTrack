
package com.example.nutritrack.network

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.tasks.await
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {

    // IP laptop dan prefix route backend Express
    private const val BASE_URL = "http://192.168.18.11:3000/api/"
    private val authInterceptor = Interceptor { chain ->

        val originalRequest = chain.request()
        val currentUser = FirebaseAuth.getInstance().currentUser

        val token = if (currentUser != null) {
            runBlocking {
                try {
                    currentUser.getIdToken(false).await().token
                } catch (e: Exception) {
                    Log.e("ApiClient", "Gagal mengambil Firebase token", e)
                    null
                }
            }
        } else {
            null
        }

        val requestBuilder = originalRequest.newBuilder()

        if (!token.isNullOrBlank()) {
            requestBuilder.header("Authorization", "Bearer $token")
        }

        chain.proceed(requestBuilder.build())
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    val apiService: NutriTrackApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NutriTrackApiService::class.java)
    }
}
