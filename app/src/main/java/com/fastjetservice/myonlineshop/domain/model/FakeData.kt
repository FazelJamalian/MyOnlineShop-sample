package com.fastjetservice.myonlineshop.domain.model

import com.fastjetservice.myonlineshop.R

object FakeData {
    val categoriesItems = listOf(
        Categories(
            title = "زنانه",
            icon = R.drawable.dress
        ),
        Categories(
            title = "مردانه",
            icon = R.drawable.shirt
        ),
        Categories(
            title = "پسرانه",
            icon = R.drawable.tshirt
        ),
        Categories(
            title = "دخترانه",
            icon = R.drawable.wemonshirt
        ),
        Categories(
            title = "کفش",
            icon = R.drawable.shoes
        ),
        Categories(
            title = "بچگانه",
            icon = R.drawable.kido
        )
    )
    val categoriesItems1 = listOf(
        Categories(
            title = "بلوز و پیراهن", icon = R.drawable.rectangle1
        ), Categories(
            title = "تیشرت و پولیور", icon = R.drawable.rectangle2
        ), Categories(
            title = "راحتی", icon = R.drawable.rectangle3
        ), Categories(
            title = "شلوار و شلوارک", icon = R.drawable.rectangle4
        ), Categories(
            title = "جوراب", icon = R.drawable.rectangle6
        ), Categories(
            title = "کیف", icon = R.drawable.rectangle5
        )
    )
    val productsPopular = listOf(
        ProductPopular(
            imgId = R.drawable.manshirt,
            title = "مانتو بافت زنانه اچ اند ام",
            discount = "10%",
            oldPrice = "2،000،000 ",
            newPrice = "1،550،000 تومان",
            hasDiscount = true
        ),
        ProductPopular(
            imgId = R.drawable.women,
            title = "مانتو زنانه پروت",
            discount = "",
            oldPrice = "6,300,000",
            newPrice = "5,760,000",
            hasDiscount = false
        ),
        ProductPopular(
            imgId = R.drawable.setswishirtshalvar,
            title = "ست سویشرت شلوار مردانه",
            discount = "10$",
            oldPrice = "2,000,000",
            newPrice = "1,550,000",
            hasDiscount = true
        ),
        ProductPopular(
            imgId = R.drawable.one,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ),
        ProductPopular(
            imgId = R.drawable.two,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ),
        ProductPopular(
            imgId = R.drawable.three,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ),
        ProductPopular(
            imgId = R.drawable.four,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ),
    )

    val mansPopularProduct = listOf(
        ProductPopular(
            imgId = R.drawable.setswishirtshalvar,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ), ProductPopular(
            imgId = R.drawable.manshirt,
            title = "مانتو بافت زنانه اچ اند ام",
            discount = "10%",
            oldPrice = "2،000،000 ",
            newPrice = "1،550،000",
            hasDiscount = true
        ), ProductPopular(
            imgId = R.drawable.four,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ), ProductPopular(
            imgId = R.drawable.women,
            title = "مانتو زنانه پروت",
            discount = "",
            oldPrice = "6,300,000",
            newPrice = "5,760,000",
            hasDiscount = false
        ), ProductPopular(
            imgId = R.drawable.setswishirtshalvar,
            title = "ست سویشرت شلوار مردانه",
            discount = "10$",
            oldPrice = "2,000,000",
            newPrice = "1,550,000",
            hasDiscount = true
        ), ProductPopular(
            imgId = R.drawable.one,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ), ProductPopular(
            imgId = R.drawable.four,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ), ProductPopular(
            imgId = R.drawable.three,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ), ProductPopular(
            imgId = R.drawable.four,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ), ProductPopular(
            imgId = R.drawable.two,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ), ProductPopular(
            imgId = R.drawable.manshirt,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        )
    )
}