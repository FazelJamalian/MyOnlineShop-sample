package com.fastjetservice.myonlineshop.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fastjetservice.myonlineshop.data.local.ds.DataStoreManager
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
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    var otpCode = MutableStateFlow("")
    var isLoggedIn = MutableStateFlow(false)

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    fun requestOtp(identifier: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = loginUserUseCase(identifier)
                if (response.success) {
                    otpCode.value = response.message
                    _authState.value = AuthState.Success(response.message)
                } else {
                    _authState.value = AuthState.Error(response.message)
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error("خطا در اتصال به سرور")
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun verifyOtp(identifier: String?, code: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = verifyOtpUseCase(identifier.toString(), code)
                if (response.success) {
                    dataStoreManager.saveLoginState(true)
                    _authState.value = AuthState.Success("ورود موفق بود ✅")
                } else {
                    _authState.value = AuthState.Error("کد اشتباهه ❌")
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error("خطا در اتصال به سرور")
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun resetAuthState() {
        _authState.value = AuthState.Idle
    }
}

sealed class AuthState {
    object Idle : AuthState()
    data class Success(val message: String) : AuthState()
    data class Error(val message: String) : AuthState()
}
