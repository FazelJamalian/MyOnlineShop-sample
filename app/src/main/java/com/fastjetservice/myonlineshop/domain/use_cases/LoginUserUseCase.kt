package com.fastjetservice.myonlineshop.domain.use_cases

import com.fastjetservice.myonlineshop.data.remote.dto.model.GeneralResponse
import com.fastjetservice.myonlineshop.data.remote.dto.response.OtpResponse
import com.fastjetservice.myonlineshop.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(identifier: String): GeneralResponse {
        return repository.requestOtp(identifier)
    }
}
