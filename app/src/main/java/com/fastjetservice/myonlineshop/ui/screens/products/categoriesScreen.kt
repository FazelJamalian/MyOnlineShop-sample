package com.fastjetservice.myonlineshop.ui.screens.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.ui.navigation.Screens
import com.fastjetservice.myonlineshop.ui.screens.common.AnimatedNavDrawer
import com.fastjetservice.myonlineshop.ui.screens.common.AppBottomBar
import com.fastjetservice.myonlineshop.ui.screens.common.AppTopBar
import com.fastjetservice.myonlineshop.util.Constants

/**
 * یک تابع پیش‌نمایش برای نمایش صفحه `CategoriesScreen` در محیط توسعه.
 */
@Preview(showBackground = true)
@Composable
fun CategoriesScreenPreview() {
    val previewNavController = rememberNavController()
    CategoriesScreen(navController = previewNavController)
}

/**
 * این کامپوزبل، صفحه اصلی نمایش دسته‌بندی‌های محصولات را پیاده‌سازی می‌کند.
 *
 * این صفحه شامل موارد زیر است:
 * - یک تصویر بزرگ در بالا که می‌تواند به عنوان اسلایدر یا بنر تبلیغاتی استفاده شود.
 * - یک گرید از کارت‌های دسته‌بندی که با کلیک بر روی هر کدام، کاربر به صفحه مربوطه هدایت می‌شود.
 * - این صفحه از یک Scaffold با TopBar، BottomBar و Navigation Drawer بهره می‌برد.
 *
 * @param navController کنترل‌کننده ناوبری برای مدیریت جابجایی بین صفحات.
 */
@Composable
fun CategoriesScreen(navController: NavController, viewModel: ProductViewModel = hiltViewModel()) {

    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    // TODO: لیست دسته‌بندی‌ها باید از یک منبع پویا (مانند ViewModel) دریافت شود.
    val categoriesItems by viewModel.categories.collectAsState()
    /*listOf(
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
    )*/
    Scaffold(
        topBar = {
            AppTopBar(scope, drawerState)
        },
        bottomBar = {
            AppBottomBar(navController)
        }
    ) { innerPadding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color(0xffFCF3EC))
            ) {
                Image(
                    painter = painterResource(R.drawable.slidere),
                    contentScale = ContentScale.Crop,
                    contentDescription = "slider",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 30.dp, start = 16.dp, end = 16.dp, bottom = 30.dp)
                )
                Text(
                    "دسته بندی",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 23.dp),
                    fontSize = 24.sp,
                    fontWeight = FontWeight(800),
                    color = Color.Black,
                    textAlign = TextAlign.Right
                )
                LazyHorizontalGrid(
                    rows = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(230.dp)
                        .padding(start = 22.dp, end = 22.dp, bottom = 22.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    items(categoriesItems) { item ->
                        val imageUrl = Constants.BASE_URL + item.image
                        Card(
                            modifier = Modifier
                                .width(110.dp)
                                .height(30.dp)
                                .padding(start = 10.dp, top = 20.dp)
                                .clickable {
                                    navController.navigate(Screens.ChosenClothes.paramsWithArgs("TODO()"))
                                },
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            )
                        ) {
                            Column(
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                AsyncImage(
                                    model = imageUrl,
                                    contentDescription = item.name,
                                    modifier = Modifier
                                        .size(50.dp)
                                        .padding(4.dp),
                                )
                                Text(
                                    text = item.name.toString(),
                                    modifier = Modifier.padding(top = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            AnimatedNavDrawer(drawerState, navController)

        }
    }
}
