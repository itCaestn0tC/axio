package com.axio.realanalysis.data.api

import com.axio.realanalysis.data.models.*
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {

    @GET("hints")
    suspend fun getHints(
        @Query("problemId") problemId: String,
        @Query("goal") goal: String,
        @Query("error") error: String?
    ): List<Hint>

    // --- AUTH ---
    @POST("/auth/login")
    suspend fun login(@Body request: AuthRequest): AuthResponse

    @POST("/auth/register")
    suspend fun register(@Body request: AuthRequest): AuthResponse

    // --- USER ---
    @GET("/users/me")
    suspend fun getCurrentUser(): User

    // --- PROBLEM GENERATION ---
    @GET("/generate")
    suspend fun generateProblem(
        @Query("topic") topic: String,
        @Query("level") level: String
    ): ProblemResponse

    // --- PROOF STEP VERIFICATION ---
    @POST("/verify-step")
    suspend fun verifyStep(
        @Body request: ProofStepRequest
    ): ProofStepResponse
}
package com.axio.realanalysis.data.api

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {

    private const val BASE_URL = "http://10.0.2.2:8000"
    // 10.0.2.2 = Android emulator connecting to your laptop backend

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}
