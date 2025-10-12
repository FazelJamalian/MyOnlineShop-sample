package com.fastjetservice.myonlineshop.domain.use_cases

import com.fastjetservice.myonlineshop.data.remote.dto.response.VerifyOtpResponse
import com.fastjetservice.myonlineshop.domain.repository.AuthRepository
import javax.inject.Inject

class VerifyOtpUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(identifier: String, code: String): VerifyOtpResponse {
        return repository.verifyOtp(identifier, code)
    }
}
