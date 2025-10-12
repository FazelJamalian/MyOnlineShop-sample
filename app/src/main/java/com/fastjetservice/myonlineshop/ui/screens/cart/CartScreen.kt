package com.fastjetservice.myonlineshop.ui.screens.cart

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Minimize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.ui.navigation.Screens
import com.fastjetservice.myonlineshop.ui.screens.common.AnimatedNavDrawer
import com.fastjetservice.myonlineshop.ui.screens.common.AppBottomBar
import com.fastjetservice.myonlineshop.ui.screens.common.AppTopBar

/**
 * یک تابع پیش‌نمایش برای نمایش صفحه `ShoppingCartScreen` در محیط توسعه.
 */
@Preview(showBackground = true)
@Composable
fun ShoppingCartScreenPreview() {
    val previewNavController = rememberNavController()
    ShoppingCartScreen(navController = previewNavController)
}

/**
 * این کامپوزبل، صفحه سبد خرید کاربر را نمایش می‌دهد.
 *
 * این صفحه شامل موارد زیر است:
 * - لیستی از محصولاتی که کاربر به سبد خرید اضافه کرده است.
 * - یک کارت در پایین صفحه که جمع قیمت، تخفیف و مبلغ نهایی را نمایش می‌دهد.
 * - یک دکمه برای ادامه فرآیند خرید و رفتن به صفحه پرداخت نهایی.
 *
 * @param navController کنترل‌کننده ناوبری برای مدیریت جابجایی بین صفحات.
 */
@Composable
fun ShoppingCartScreen(navController: NavController) {
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    // TODO: داده‌های سبد خرید باید از ViewModel یا Repository دریافت شوند.
    val shoppingCartList = remember {
        mutableStateListOf(
            ShoppingCartItemModal(
                imgId = R.drawable.four,
                title = "ست سوییشرت و شلوار مردانه",
                price = 1500000
            ),
            ShoppingCartItemModal(
                imgId = R.drawable.two,
                title = "ست سوییشرت و شلوار مردانه",
                price = 1500000
            ),
            ShoppingCartItemModal(
                imgId = R.drawable.three,
                title = "ست سوییشرت و شلوار مردانه",
                price = 1500000
            ),
            ShoppingCartItemModal(
                imgId = R.drawable.productimage,
                title = "ست سوییشرت و شلوار مردانه",
                price = 1500000
            )
        )
    }
    Scaffold(
        topBar = { AppTopBar(scope, drawerState) },
        bottomBar = { AppBottomBar(navController) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(color = Color(0xffFCF3EC))
        ) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "سفارشات من",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 20.dp),
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        textAlign = TextAlign.Right,
                        fontSize = 22.sp
                    )
                    Spacer(Modifier.height(15.dp))

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        items(shoppingCartList) { item ->
                            ShoppingCartItem(
                                imgId = item.imgId,
                                title = item.title,
                                price = item.price,
                                oldPrice = 5000000
                            )
                            Spacer(Modifier.height(10.dp))
                        }
                    }
                }

                Card(
                    shape = RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp),
                    elevation = CardDefaults.elevatedCardElevation(15.dp),
                    modifier = Modifier
                        .width(350.dp)
                        .height(210.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(10.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "تومان 11،100،000",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.DarkGray,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                            Text(
                                "جمع قیمت :",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.DarkGray,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                        }
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "1،550،000 تومان",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.Red,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                            Text(
                                "تخفیف:",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.Red,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                        }
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "9،850،000 تومان",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.DarkGray,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                            Text(
                                "مبلغ نهایی:",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.DarkGray,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                        }
                        Button(
                            onClick = {
                                navController.navigate(Screens.FinalPayment.route)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    brush = Brush.horizontalGradient(
                                        listOf(
                                            Color(0xffE02508),
                                            Color(0xffFE593E)
                                        )
                                    ),
                                    shape = RoundedCornerShape(18.dp)
                                ),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                        ) {
                            Text(
                                text = "ادامه  خرید",
                                fontWeight = FontWeight(600),
                                fontSize = 18.sp
                            )
                        }
                    }
                }

            }
            AnimatedNavDrawer(drawerState, navController)
        }
    }
}

/**
 * این کامپوزبل، یک آیتم تنها در سبد خرید را نمایش می‌دهد.
 *
 * این آیتم شامل تصویر محصول، عنوان، قیمت و دکمه‌هایی برای افزایش یا کاهش تعداد محصول است.
 *
 * @param imgId آیدی تصویر محصول.
 * @param title عنوان محصول.
 * @param price قیمت فعلی محصول.
 * @param oldPrice قیمت قبلی محصول (برای نمایش تخفیف).
 */
@Composable
fun ShoppingCartItem(imgId: Int, title: String, price: Int, oldPrice: Int) {
    var count by remember {
        mutableIntStateOf(0)
    }
    Box(
        modifier = Modifier
            .width(350.dp)
            .height(110.dp)
            .background(color = Color.White, shape = RoundedCornerShape(18.dp))
            .padding(end = 5.dp)
    ) {
        Row(
            Modifier
                .fillMaxSize()
                .padding(vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                Modifier
                    .weight(3f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = title,
                    fontSize = 15.sp,
                    color = Color.Black,
                    fontWeight = FontWeight(500),
                    textAlign = TextAlign.Right,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                        .basicMarquee(),
                    maxLines = 1
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 10.dp)
                ) {
                    Text(
                        text = "تومان",
                        fontSize = 12.sp,
                        color = Color.Black,
                        fontWeight = FontWeight(500)
                    )
                    Text(
                        text = price.toString(),
                        fontSize = 12.sp,
                        color = Color.Black,
                        fontWeight = FontWeight(500),
                        modifier = Modifier.padding(horizontal = 5.dp)
                    )
                    Text(
                        text = oldPrice.toString(),
                        fontSize = 12.sp,
                        color = Color.Black,
                        fontWeight = FontWeight(500),
                        textDecoration = TextDecoration.LineThrough
                    )
                }
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .width(94.dp)
                    .height(88.dp)
                    .background(color = Color(0xffEBEBEB), shape = RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(imgId),
                    contentDescription = "",
                    modifier = Modifier.size(74.dp)
                )
            }
            Spacer(Modifier.width(5.dp))
            Box(
                Modifier
                    .fillMaxHeight()
                    .weight(.5f)
                    .background(color = Color(0xffFCF3EC), shape = RoundedCornerShape(18.dp))
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "",
                        tint = Color.Green,
                        modifier = Modifier
                            .size(25.dp)
                            .clickable {
                                if (count < 5) {
                                    count++
                                }
                            }
                    )
                    Text(
                        text = count.toString(),
                    )
                    Icon(
                        imageVector = Icons.Filled.Minimize,
                        contentDescription = "",
                        tint = Color.Red,
                        modifier = Modifier
                            .size(25.dp)
                            .clickable {
                                if (count > 0) {
                                    count--
                                }
                            }
                    )
                }
            }
        }
    }
}

/**
 * مدل داده برای یک آیتم در سبد خرید.
 * TODO: این کلاس باید به یک فایل جداگانه در پکیج model منتقل شود.
 */
data class ShoppingCartItemModal(
    val imgId: Int,
    val title: String,
    val price: Int
)
