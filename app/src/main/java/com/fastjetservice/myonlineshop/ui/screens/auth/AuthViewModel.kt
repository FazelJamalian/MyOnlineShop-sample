package com.fastjetservice.myonlineshop.ui.screens.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fastjetservice.myonlineshop.data.local.ds.DataStoreManager
import com.fastjetservice.myonlineshop.data.remote.dto.model.GeneralResponse
import com.fastjetservice.myonlineshop.domain.use_case.GetUserNameUseCase
import com.fastjetservice.myonlineshop.domain.use_case.SetUserNameUseCase
import com.fastjetservice.myonlineshop.domain.use_cases.LoginUserUseCase
import com.fastjetservice.myonlineshop.domain.use_cases.VerifyOtpUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUserUseCase: LoginUserUseCase,
    private val verifyOtpUseCase: VerifyOtpUseCase,
    private val getUserUseCase: GetUserNameUseCase,
    private val setUserNameUseCase: SetUserNameUseCase,
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    var isLoggedIn = dataStoreManager.getLoginState()

    private val _otpCode = MutableStateFlow("")
    val otpCode: StateFlow<String> = _otpCode

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading


    fun requestOtp(email: String): String {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = loginUserUseCase(email)
                if (response.success) {
                    _otpCode.value = response.message
                }
            } catch (e: Exception) {
                Log.e("AuthViewModel", "Error in requestOtp: ${e.message}")
            } finally {
                _isLoading.value = false
            }
        }
        return otpCode.value
    }

    suspend fun verifyOtp(email: String?, code: String): GeneralResponse {
        _isLoading.value = true
        return try {
            val response = verifyOtpUseCase(email.toString(), code)
            if (response.success) {
                dataStoreManager.saveLoginState(true)
            }
            // The response from the use case is returned directly
            response
        } catch (e: Exception) {
            Log.e("AuthViewModel", "Error in verifyOtp: ${e.message}")
            // Return a failure response in case of an exception
            GeneralResponse(false, e.message ?: "An unknown error occurred")
        } finally {
            _isLoading.value = false
        }
    }

    suspend fun getUserName(email: String): GeneralResponse {
        _isLoading.value = true
        return try {
            getUserUseCase(email)
        } catch (e: Exception) {
            Log.e("AuthViewModel", "Error in getUserName: ${e.message}")
            GeneralResponse(success = false, message = e.message ?: "Failed to get user name")
        } finally {
            _isLoading.value = false
        }
    }

    suspend fun setUserName(email: String,name: String): GeneralResponse {
        _isLoading.value = true
        return try {
            setUserNameUseCase(email = email, name = name)
        } catch (e: Exception) {
            Log.e("AuthViewModel", "Error in setUserName: ${e.message}")
            GeneralResponse(success = false, message = e.message ?: "An unknown error occurred")
        } finally {
            _isLoading.value = false
        }
    }


}


