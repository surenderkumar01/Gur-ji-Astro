package com.example.gurujiastro.core.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gurujiastro.core.common.NetworkResponse
import com.example.gurujiastro.core.data.model.apiService.LoginResponse
import com.example.gurujiastro.core.data.repositoryImp.authRepositoryImp
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
@HiltViewModel
class LoginViewModel @Inject constructor( val repositoryImp: authRepositoryImp): ViewModel() {
    private val apiState= MutableStateFlow<NetworkResponse<LoginResponse>>(NetworkResponse.Idle)
    val _apiState= apiState.asStateFlow()

    fun login(phone:String,password: String){
        viewModelScope.launch {

           val data =repositoryImp.login(phone,password)
            apiState.value=data
        }
    }

}