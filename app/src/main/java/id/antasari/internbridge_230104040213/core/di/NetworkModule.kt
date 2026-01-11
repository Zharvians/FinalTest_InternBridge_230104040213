package id.antasari.internbridge_230104040213.core.di

import id.antasari.internbridge_230104040213.core.network.ApiClient
import id.antasari.internbridge_230104040213.core.network.ApiService

object NetworkModule {

    fun provideApiService(): ApiService {
        return ApiClient.createService(ApiService::class.java)
    }
}
