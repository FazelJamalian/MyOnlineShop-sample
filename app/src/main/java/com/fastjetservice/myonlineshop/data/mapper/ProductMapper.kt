package com.fastjetservice.myonlineshop.data.mapper


import com.fastjetservice.myonlineshop.data.remote.dto.model.SingleProductDto
import com.fastjetservice.myonlineshop.domain.model.SingleProduct

/*

*/
/**
 * Converts the API response for categories (CategoriesResponse) into a list of domain Category objects.
 * This assumes 'CategoriesResponse' has a property like 'categories' which is a List.
 * Modify 'dto.categories' if your property has a different name.
 *//*

fun CategoriesResponse.toDomain(): List<Category> {
    // Assuming CategoriesResponse has a property, e.g., `data` or `categories`, that holds the list.
    // Let's assume the property is named 'data' and it's a List of Strings for the category names.
    return this.map { category ->
        Category(
            id = category.id,
            name = category.name,
            image = category.image,
        )
    }
}

*/
/**
 * Converts the API response for a list of products (ProductsResponse) into a list of domain Product objects.
 * This assumes 'ProductsResponse' contains a list of product DTOs.
 * Modify 'dto.products' if your property has a different name.
 *//*

fun ProductsResponse.toDomain(): List<Product> {
    // Assuming ProductsResponse has a property, e.g., `products` or `data`.
    // Let's assume it is `data` and contains a list of product DTOs.
    return this.map { productDto ->
        Product(
            id = productDto.id,
            name = productDto.name,
            image = productDto.image,
            price = productDto.price,
            discount = productDto.discount,
            // You might add more fields here if your domain 'Product' model requires them
        )
    }
}
*/

/**
 * Converts the API DTO for a single product (SingleProductDto) into a domain SingleProduct object.
 */
fun SingleProductDto.toDomain(): SingleProduct {
    return SingleProduct(
        id = id,
        name = name,
        rate = rate,
        description = description,
        price = price,
        discount = discount,
        feature = feature,
        images = images,
        comments = comments
    )
}