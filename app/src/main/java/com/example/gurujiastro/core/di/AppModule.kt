package com.example.gurujiastro.core.di

import com.example.gurujiastro.core.common.API
import com.example.gurujiastro.core.data.remote.api.apiService
import com.example.gurujiastro.core.data.repositoryImp.authRepositoryImp
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

//create Retrofite Instance
    @Provides
    @Singleton
    fun apiInstaceProvider()= Retrofit.Builder()
        .baseUrl(API.BASE_URL)
        .addConverterFactory(   GsonConverterFactory.create())
        .build()


    @Provides
    @Singleton
    fun apiServiceProvider(retrofit: Retrofit)=retrofit.create(apiService::class.java)

//repository to get apiService
    @Provides
    @Singleton
    fun repositoryProvider(apiService: apiService): authRepositoryImp {
     return authRepositoryImp(apiService)
    }

    // Create ( otp ) Retrofite Instance

//    @Provides
//    @Singleton
//    fun apiInstaceOtpProvider()= Retrofit.Builder()
//        .baseUrl(API.BASE_URL_OTP)
//        .addConverterFactory(   GsonConverterFactory.create())
//        .build()


}