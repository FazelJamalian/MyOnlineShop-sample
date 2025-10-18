package com.fastjetservice.myonlineshop.domain.use_cases

import com.fastjetservice.myonlineshop.domain.model.Banner
import com.fastjetservice.myonlineshop.domain.model.Category
import com.fastjetservice.myonlineshop.domain.model.HomeData
import com.fastjetservice.myonlineshop.domain.model.Product
import com.fastjetservice.myonlineshop.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetHomeDataUseCase @Inject constructor(private val homeRepository: HomeRepository) {
    // Returns a Flow of HomeData directly. Errors will be handled by the collector.
    operator fun invoke(): Flow<HomeData> = flow {
        val data = homeRepository.getHomeData()
        val homeData = HomeData(
            banners = data.banners?.map { banner ->
                Banner(
                    image = banner.image,
                    link = banner.link
                )
            }?.toCollection(ArrayList()) ?: ArrayList(),
            categories = data.categories?.map { category ->
                Category(
                    id = category.id,
                    name = category.name,
                    image = category.image
                )
            }?.toCollection(ArrayList()) ?: ArrayList(),
            products = data.products?.map { product ->
                Product(
                    id = product.id,
                    image = product.image,
                    name = product.name,
                    price = product.price,
                    discount = product.discount
                )
            }?.toCollection(ArrayList()) ?: ArrayList()
        )
        emit(homeData)
    }
}
