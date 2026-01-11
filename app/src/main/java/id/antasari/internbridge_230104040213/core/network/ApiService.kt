package id.antasari.internbridge_230104040213.core.network

import id.antasari.internbridge_230104040213.model.User
import id.antasari.internbridge_230104040213.model.Report
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    // =====================
    // AUTH
    // =====================
    @POST("auth/login")
    suspend fun login(@Body body: Map<String, String>): User

    @POST("auth/register")
    suspend fun register(@Body body: Map<String, String>): User

    @POST("auth/verify")
    suspend fun verifyOtp(@Body body: Map<String, String>): Boolean

    // =====================
    // REPORTING
    // =====================
    @GET("reports/user/{userId}")
    suspend fun getUserReports(@Path("userId") userId: String): List<Report>
}
