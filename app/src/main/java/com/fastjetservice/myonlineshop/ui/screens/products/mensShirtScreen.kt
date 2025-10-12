package com.fastjetservice.myonlineshop.ui.screens.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.ui.screens.common.AnimatedNavDrawer
import com.fastjetservice.myonlineshop.ui.screens.common.AppBottomBar
import com.fastjetservice.myonlineshop.ui.screens.common.AppTopBar

/**
 * یک تابع پیش‌نمایش برای نمایش صفحه `MensShirtScreen` در محیط توسعه.
 */
@Preview(showBackground = true)
@Composable
fun MensShirtScreenPreview() {
    val previewNavController = rememberNavController()
    MensShirtScreen(navController = previewNavController, imgId = R.drawable.manshirt)
}

/**
 * این کامپوزبل، صفحه نمایش لیستی از محصولات مربوط به یک دسته‌بندی خاص (مانند پیراهن مردانه) را پیاده‌سازی می‌کند.
 *
 * این صفحه شامل موارد زیر است:
 * - یک نوار دسته‌بندی افقی برای جابجایی بین زیرمجموعه‌ها.
 * - یک نوار جستجو برای فیلتر کردن محصولات.
 * - یک گرید از محصولات که به صورت عمودی قابل اسکرول است.
 * - این صفحه از یک Scaffold با TopBar، BottomBar و Navigation Drawer استفاده می‌کند.
 *
 * @param imgId آیدی تصویر دسته‌بندی انتخاب شده که برای هایلایت کردن آیکون آن دسته استفاده می‌شود.
 * @param navController کنترل‌کننده ناوبری برای مدیریت جابجایی بین صفحات.
 */
@Composable
fun MensShirtScreen(imgId: Int?, navController: NavController) {

    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    var searchTextField by remember {
        mutableStateOf("")
    }
    // TODO: داده‌های زیر باید از ViewModel یا Repository دریافت شوند.
    val categoriesItems = listOf(
        Categories(
            title = "بلوز و پیراهن",
            icon = R.drawable.rectangle1
        ),
        Categories(
            title = "تیشرت و پولیور",
            icon = R.drawable.rectangle2
        ),
        Categories(
            title = "راحتی",
            icon = R.drawable.rectangle3
        ),
        Categories(
            title = "شلوار و شلوارک",
            icon = R.drawable.rectangle4
        ),
        Categories(
            title = "جوراب",
            icon = R.drawable.rectangle6
        ),
        Categories(
            title = "کیف",
            icon = R.drawable.rectangle5
        )
    )

    val productsPopular = listOf(
        ProductPopular(
            imgId = R.drawable.setswishirtshalvar,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ),
        ProductPopular(
            imgId = R.drawable.manshirt,
            title = "مانتو بافت زنانه اچ اند ام",
            discount = "10%",
            oldPrice = "2،000،000 ",
            newPrice = "1،550،000",
            hasDiscount = true
        ),
        ProductPopular(
            imgId = R.drawable.four,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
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
            imgId = R.drawable.four,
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
        ProductPopular(
            imgId = R.drawable.two,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ),
        ProductPopular(
            imgId = R.drawable.manshirt,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        )
    )

    Scaffold(
        topBar = { AppTopBar(scope, drawerState) },
        bottomBar = { AppBottomBar(navController) }
    ) { innerPadding ->
        Box {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(color = Color(0xffFCF3EC))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    categoriesItems.forEach { item ->
                        val borderColor =
                            if (item.icon == imgId) Color(0xffEF472C) else Color.Transparent
                        val size = if (item.icon == imgId) 62 else 52
                        val imgSize = if (item.icon == imgId) 42 else 35
                        val imgColor2 = if (item.icon == imgId) Color.Black else Color.LightGray
                        val imgColor1 = if (item.icon == imgId) Color.White else Color.DarkGray
                        Card(
                            modifier = Modifier
                                .padding(vertical = 10.dp)
                                .size(size.dp)
                                .border(
                                    width = 1.dp,
                                    color = borderColor,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .background(color = Color.White, shape = RoundedCornerShape(14.dp))
                                .padding(8.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    painter = painterResource(item.icon),
                                    contentDescription = item.title,
                                    modifier = Modifier
                                        .size(imgSize.dp)
                                        .padding(3.dp),
                                    colorFilter = ColorFilter.lighting(
                                        multiply = imgColor1,
                                        add = imgColor2
                                    )
                                )
                            }
                        }
                    }
                }
                Text(
                    "پوشاک مردانه",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 23.dp, top = 20.dp),
                    fontSize = 22.sp,
                    fontWeight = FontWeight(800),
                    color = Color.Black,
                    textAlign = TextAlign.Right
                )
                TextField(
                    value = searchTextField,
                    onValueChange = {
                        searchTextField = it
                    },
                    trailingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.searchnormal),
                            contentDescription = "search",
                            tint = Color(0XffFE593E),
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    placeholder = {
                        Text(
                            text = "هرچی میخوای جستوجو کن...",
                            modifier = Modifier
                                .fillMaxWidth(),
                            textAlign = TextAlign.Right,
                            style = TextStyle(textDirection = TextDirection.Rtl),
                            color = Color(0xffA1A0A0),
                            fontSize = 15.sp
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .padding(start = 25.dp, end = 20.dp, top = 8.dp),
                    textStyle = TextStyle(
                        textAlign = TextAlign.Right,
                        textDirection = TextDirection.Rtl
                    ),
                    shape = RoundedCornerShape(18.dp)
                )

                Text(
                    "بلوز و پیراهن",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 23.dp, top = 20.dp),
                    fontSize = 20.sp,
                    fontWeight = FontWeight(800),
                    color = Color.Black,
                    textAlign = TextAlign.Right
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    contentPadding = PaddingValues(top = 10.dp)
                ) {
                    items(productsPopular) { item ->
                        MostPopular(
                            imgId = item.imgId,
                            title = item.title,
                            oldPrice = item.oldPrice,
                            newPrice = item.newPrice,
                            discount = item.discount,
                            hasDiscount = item.hasDiscount,
                            titleFontSize = 14,
                            newPriceFontSize = 12,
                            oldPriceFontSize = 10,
                            navController = navController,
                            isBookMarked = item.isBookMarked
                        )
                    }
                }

            }
            AnimatedNavDrawer(drawerState, navController)
        }
    }

}
