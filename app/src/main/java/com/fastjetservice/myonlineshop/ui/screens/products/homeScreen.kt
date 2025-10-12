package com.fastjetservice.myonlineshop.ui.screens.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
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

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() { // Create a new Preview function
    val previewNavController = rememberNavController()
    HomeScreen(navController = previewNavController)
}

@Composable
fun HomeScreen(navController: NavController) {

    var searchTextField by remember {
        mutableStateOf("")
    }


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
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color(0xffFCF3EC))
                    .verticalScroll(rememberScrollState())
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
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 20.dp),
                    reverseLayout = true
                ) {
                    items(categoriesItems) { item ->
                        CategoriesUiItems(item.icon, item.title)
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 24.dp, end = 24.dp, top = 30.dp)
                ) {
                    IconButton(
                        onClick = {},
                        modifier = Modifier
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
                        .padding(end = 10.dp),
                    reverseLayout = true
                ) {
                    items(productsPopular) { item ->
                        MostPopular(
                            imgId = item.imgId,
                            title = item.title,
                            oldPrice = item.oldPrice,
                            newPrice = item.newPrice,
                            discount = item.discount,
                            hasDiscount = item.hasDiscount,
                            titleFontSize = 16,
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


data class ProductPopular(
    val imgId: Int,
    val title: String,
    val oldPrice: String,
    val newPrice: String,
    val discount: String,
    val hasDiscount: Boolean = false,
    val isBookMarked: Boolean = false
)

@Composable
fun MostPopular(
    imgId: Int,
    title: String,
    oldPrice: String,
    newPrice: String,
    discount: String,
    hasDiscount: Boolean,
    titleFontSize: Int,
    newPriceFontSize: Int,
    oldPriceFontSize: Int,
    navController: NavController,
    isBookMarked: Boolean
) {
    Box(
        modifier = Modifier
            .padding(start = 10.dp, bottom = 10.dp)
            .width(200.dp)
            .height(250.dp)
            .clip(RoundedCornerShape(23.dp))
            .clickable {
                navController.navigate(Screens.Product.route)
            }
            .background(color = Color(0xffEBEBEB))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(imgId),
                contentDescription = "shirt",
                modifier = Modifier
                    .size(140.dp)
                    .padding(top = 10.dp)
            )
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.CenterStart
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 15.dp, vertical = 10.dp),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.elevatedCardElevation(5.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Text(
                        text = title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .padding(end = 10.dp, top = 8.dp)
                            .basicMarquee(),
                        textAlign = TextAlign.Right,
                        fontSize = titleFontSize.sp,
                        fontWeight = FontWeight(500),
                        maxLines = 1
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = newPrice,
                            color = Color(0xff333333),
                            modifier = Modifier.padding(start = 15.dp),
                            fontSize = newPriceFontSize.sp
                        )
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .width(85.dp)
                                .height(24.dp)
                        ) {
                            Text(
                                text = oldPrice,
                                textDecoration = TextDecoration.LineThrough,
                                modifier = Modifier.padding(start = 8.dp),
                                fontSize = oldPriceFontSize.sp,
                                style = TextStyle(),
                                color = Color(0xff6F6D6D)
                            )
                        }
                    }
                }
                IconButton(
                    onClick = {},
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .padding(start = 3.dp)
                        .background(
                            brush = Brush.linearGradient(
                                listOf(
                                    Color(0xffFD583D),
                                    Color(0xffE32A0D),
                                ),
                            ),
                            shape = CircleShape
                        )
                        .size(27.dp),
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        tint = Color.White,
                        contentDescription = "",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Row(
                modifier = Modifier
                    .weight(2f)
                    .padding(15.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (isBookMarked) {
                    Icon(
                        imageVector = Icons.Rounded.Bookmark,
                        contentDescription = "",
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
            if (hasDiscount) {
                Box(
                    modifier = Modifier
                        .weight(.5f)
                        .padding(top = 20.dp)
                        .width(40.dp)
                        .height(21.dp)
                        .background(
                            brush = Brush.linearGradient(
                                listOf(
                                    Color(0xffFD583D),
                                    Color(0xffE32A0D),
                                )
                            ),
                            shape = RoundedCornerShape(topStart = 10.dp, bottomStart = 10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = discount,
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight(800),
                    )
                }
            }
        }
    }
}


@Composable
fun CategoriesUiItems(imgId: Int, title: String) {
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
            Image(
                painter = painterResource(imgId),
                contentDescription = title,
                modifier = Modifier
                    .size(43.dp)
                    .padding(4.dp)
            )
            Text(
                text = title,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}

/*
@Composable
fun AnimateHomeScreen(){
    AnimatedVisibility(
        visible = drawerState.isOpen,
        enter = slideInVertically(animationSpec = tween(1000)) + fadeIn(
            animationSpec = tween(
                1000
            )
        ),
        exit = slideOutVertically(animationSpec = tween(1000)) + fadeOut(
            animationSpec = tween(
                1000
            )
        ),
        modifier = Modifier.padding(innerPadding)
    ) {
        Box(
            modifier = Modifier
                .padding(start = 7.dp, end = 7.dp, top = 10.dp)
                .fillMaxWidth()
                .fillMaxHeight(0.6f)
                .background(Color.White)
                .border(
                    width = 1.dp,
                    color = Color(0xFFFC5234),
                    shape = RoundedCornerShape(8.dp)
                )
                .clip(RoundedCornerShape(8.dp))
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp)
            ) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xffFCEDDF)
                        )
                    ) {
                        Row(
                            Modifier
                                .fillMaxSize()
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "09384740235",
                                modifier = Modifier.weight(.5f),
                                color = Color(0xff6F6D6D)
                            )
                            Text(
                                text = "شایان عظیمی",
                                textAlign = TextAlign.Right,
                                modifier = Modifier
                                    .weight(.3f)
                                    .padding(end = 8.dp)
                            )
                            Image(
                                painter = painterResource(R.drawable.shayanazimi),
                                contentDescription = "",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(37.dp)
                                    .clip(CircleShape)
                            )
                        }
                    }
                }
                item {
                    navDrawerItems.forEachIndexed { index, item ->
                        NavigationDrawerItem(
                            modifier = Modifier.padding(top = 5.dp),
                            selected = selectedNavItem == index,
                            onClick = {
                                selectedNavItem = index
                            },
                            label = {
                                Image(
                                    painter = painterResource(item.icon),
                                    contentDescription = item.title,
                                    modifier = Modifier.size(22.dp)
                                )
                            },
                            icon = {
                                Text(
                                    text = item.title,
                                    modifier = Modifier.fillMaxWidth(.9f),
                                    textAlign = TextAlign.Right
                                )
                            },
                            shape = RoundedCornerShape(8.dp),
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = Color(0xffFCEDDF),
                                unselectedContainerColor = Color.White
                            )
                        )
                    }
                }
            }
        }
    }
}*/
