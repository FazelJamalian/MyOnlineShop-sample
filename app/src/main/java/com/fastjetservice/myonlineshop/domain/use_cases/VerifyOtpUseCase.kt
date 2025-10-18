package com.fastjetservice.myonlineshop.domain.use_cases

import com.fastjetservice.myonlineshop.data.remote.dto.model.GeneralResponse
import com.fastjetservice.myonlineshop.domain.repository.AuthRepository
import javax.inject.Inject

class VerifyOtpUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String, code: String): GeneralResponse {
        return repository.verifyOtp(email, code)
    }
}
