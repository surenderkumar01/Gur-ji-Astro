package com.example.gurujiastro.core.common

import android.os.Message

sealed class NetworkResponse<out T>{
    data class Success<T>(val message: T ): NetworkResponse<T>()
    data class Error(val error: String ): NetworkResponse<Nothing>()
    data object isLoading: NetworkResponse<Nothing>()
    data object Idle: NetworkResponse<Nothing>()


}