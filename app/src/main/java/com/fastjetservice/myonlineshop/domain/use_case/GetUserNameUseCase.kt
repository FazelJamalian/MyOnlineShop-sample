package com.fastjetservice.myonlineshop.domain.use_case

import com.fastjetservice.myonlineshop.data.remote.dto.model.GeneralResponse
import com.fastjetservice.myonlineshop.domain.repository.AuthRepository
import javax.inject.Inject

class GetUserNameUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String): GeneralResponse {
        return repository.getUserName(email)

    }
}