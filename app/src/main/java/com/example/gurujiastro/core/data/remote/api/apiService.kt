package com.example.gurujiastro.core.data.remote.api

import com.example.gurujiastro.core.common.API
import com.example.gurujiastro.core.data.model.apiService.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface apiService {
    @FormUrlEncoded
    @POST(API.ENDPOINT)
    suspend fun login(
        @Field("phone")
        phone: String,

        @Field("password")
        password: String
    ): Response<LoginResponse>
}

