package com.fastjetservice.myonlineshop.ui.screens.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.domain.model.Banner
import com.fastjetservice.myonlineshop.domain.model.Category
import com.fastjetservice.myonlineshop.domain.model.Product
import com.fastjetservice.myonlineshop.ui.screens.common.AnimatedNavDrawer
import com.fastjetservice.myonlineshop.ui.screens.common.AppBottomBar
import com.fastjetservice.myonlineshop.ui.screens.common.AppTopBar
import com.fastjetservice.myonlineshop.ui.screens.common.MostPopular
import com.fastjetservice.myonlineshop.util.Constants

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    val previewNavController = rememberNavController()
    HomeScreen(navController = previewNavController)
}

@Composable
fun HomeScreen(navController: NavController, viewModel: HomeViewModel = hiltViewModel()) {
    val homeData by viewModel.homeData.collectAsState()
    var filteredBy by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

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
            // Main content area
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color(0xffFCF3EC))
                    .verticalScroll(rememberScrollState())
            ) {
                // Show loading indicator
                if (viewModel.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                }

                // Show home data when available
                homeData.let { homeData ->
                    BannersSection(banners = homeData.banners)
                    SearchSection(filteredBy = filteredBy, onValueChange = { filteredBy = it })
                    CategoriesSection(categories = homeData.categories)
                    ProductsSection(products = homeData.products, navController = navController)
                }
            }
            AnimatedNavDrawer(drawerState, navController)
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun BannersSection(banners: List<Banner>) {
    if (banners.isNotEmpty()) {
        val pagerState = rememberPagerState(pageCount = { banners.size })

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .padding(top = 30.dp, start = 16.dp, end = 16.dp, bottom = 30.dp)
        ) { page ->
            val imageUrl = Constants.BASE_URL + banners[page].image
            AsyncImage(
                model = imageUrl,
                contentDescription = "slider",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun SearchSection(filteredBy: String, onValueChange: (String) -> Unit) {
    Text(
        "تنها با یک کلیک خرید کن",
        modifier = Modifier
            .fillMaxWidth()
            .padding(end = 23.dp),
        fontSize = 18.sp,
        fontWeight = FontWeight(800),
        color = Color.Black,
        textAlign = TextAlign.Right
    )
    TextField(
        value = filteredBy,
        onValueChange = onValueChange,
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
                modifier = Modifier.fillMaxWidth(),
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
            textAlign = TextAlign.Right, textDirection = TextDirection.Rtl
        ),
        shape = RoundedCornerShape(18.dp)
    )
}

@Composable
fun CategoriesSection(categories: List<Category>) {

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(end = 20.dp), reverseLayout = true
    ) {
        items(categories) { item ->
            val imageUrl = Constants.BASE_URL + item.image
            Card(
                modifier = Modifier
                    .width(80.dp)
                    .height(96.dp)
                    .padding(start = 10.dp, top = 20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxSize()
                ) {
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = item.name.toString(),
                        modifier = Modifier
                            .size(43.dp)
                            .padding(4.dp)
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

@Composable
fun ProductsSection(products: List<Product>, navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, top = 30.dp)
    ) {
        IconButton(
            onClick = {}, modifier = Modifier
                .weight(0.1f)
                .size(27.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.arrow),
                contentDescription = "arrow back",
                modifier = Modifier.size(20.dp),
                tint = Color(0xffE02508)
            )
        }
        Text(
            text = "مشاهده همه",
            fontWeight = FontWeight(500),
            modifier = Modifier.weight(0.6f)
        )
        Text(
            text = "پرفروش ترین ها",
            fontWeight = FontWeight(800),
            modifier = Modifier.weight(0.3f),
            textAlign = TextAlign.Right,
            fontSize = 16.sp
        )
    }
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(end = 10.dp), reverseLayout = true
    ) {
        items(products) { item ->
            val imageUrl = Constants.BASE_URL + item.image
            MostPopular(
                imageUrl = imageUrl,
                title = item.name,
                oldPrice = item.price + item.discount,
                newPrice = item.price,
                discount = item.discount ?: "",
                hasDiscount = item.discount != null,
                navController = navController,
            )
        }
    }
}

