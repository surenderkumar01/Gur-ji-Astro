package com.example.gurujiastro.core.data.repositoryImp

import android.util.Log
import com.example.gurujiastro.core.common.NetworkResponse
import com.example.gurujiastro.core.data.model.apiService.LoginResponse
import com.example.gurujiastro.core.data.remote.api.apiService
import javax.inject.Inject

class authRepositoryImp @Inject constructor(val api: apiService) {


   suspend fun login(phone:String,password: String): NetworkResponse<LoginResponse>{

        return try {
            val result=  api.login(phone,password)
            if(result.isSuccessful && result.body()!=null)
                NetworkResponse.Success( result.body()!!)
              else
                NetworkResponse.Error(result.message())
        }catch (e: Exception){
            NetworkResponse.Error(e.message.toString())
        }

    }



}