package com.fastjetservice.myonlineshop.data.remote.dto.response

import com.fastjetservice.myonlineshop.domain.model.Banner

data class BannersResponse(
    val image: String,
    val link: String,
) {
    fun toDomain(): Banner {
        return Banner(
            image,
            link
        )
    }
}