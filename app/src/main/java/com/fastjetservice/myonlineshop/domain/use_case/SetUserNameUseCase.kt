package com.fastjetservice.myonlineshop.domain.use_case

import com.fastjetservice.myonlineshop.data.remote.dto.model.GeneralResponse
import com.fastjetservice.myonlineshop.domain.repository.AuthRepository
import javax.inject.Inject

class SetUserNameUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String, name: String): GeneralResponse {
        return repository.setUserName(email = email, name = name)

    }
}