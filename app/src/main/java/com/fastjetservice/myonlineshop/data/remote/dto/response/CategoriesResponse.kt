package com.fastjetservice.myonlineshop.data.remote.dto.response

import com.fastjetservice.myonlineshop.domain.model.Category
import kotlinx.coroutines.flow.Flow

data class CategoriesResponse(
    val id: Int,
    val name: String?,
    val image: String?
) {
    fun toDomain(): Category {
        return Category(
            id = id,
            name = name,
            image = image
        )


    }
}