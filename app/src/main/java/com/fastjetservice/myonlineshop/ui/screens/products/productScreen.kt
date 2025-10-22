package com.fastjetservice.myonlineshop.ui.screens.products

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarRate
import androidx.compose.material.icons.outlined.StarRate
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.domain.model.SingleProduct
import com.fastjetservice.myonlineshop.ui.screens.common.AnimatedNavDrawer
import com.fastjetservice.myonlineshop.ui.screens.common.AppBottomBar
import com.fastjetservice.myonlineshop.ui.screens.common.AppTopBar
import com.fastjetservice.myonlineshop.ui.screens.common.MostPopular
import com.fastjetservice.myonlineshop.util.Constants


@Composable
fun ProductScreen(
    navController: NavController,
    viewModel: ProductViewModel = hiltViewModel(),
    productId: String
) {
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    // 1. Observe the product state from the ViewModel.
    // The `by` keyword unwraps the State object directly into a `SingleProduct?` type.
    val singleProduct by viewModel.singleProduct

    // 2. Use LaunchedEffect to safely trigger the data loading.
    // This will run once when the screen appears, and re-run if `productId` ever changes.
    LaunchedEffect(key1 = productId) {
        val id = productId.toIntOrNull()
        if (id != null) {
            viewModel.getProductById(id)
        }
    }

    val itemsForClick = listOf("محصولات مشابه", "نظرات", "ویژگی ها", "توضیحات")
    val itemSelected = remember {
        mutableStateListOf(false, false, false, false)
    }
    val comments = singleProduct?.comments
//
//        data class UserCommentModal(
//    val name: String,
//    val comment: String,
//    val rate: Float
//)
//
//        remember {
//        mutableStateListOf(
//            UserCommentModal(
//                name = "سعیده زینلی",
//                comment = "متن نظر کاربر در اینجا نوشته می شود",
//                rate = 4.5f
//            ),
//            UserCommentModal(
//                name = "الهه لطفی",
//                comment = "عالی بود، پیشنهاد می کنم یبار امتحان کنین :)",
//                rate = 4.5f
//            ),
//            UserCommentModal(
//                name = "محنا خلیلی",
//                comment = "امکان سفارش چند رنگ رو دارم؟",
//                rate = 4.5f
//            ),
//            UserCommentModal(
//                name = "فاطمه خسروی",
//                comment = "بله با شماره 131545454 ثبت سفارش کنین",
//                rate = 4.5f
//            ),
//            UserCommentModal(
//                name = "محنا خلیلی",
//                comment = "ممنون از لطفتون",
//                rate = 4.5f
//            )
//        )
//    }

//    val productsPopular = FakeData.productsPopular
    val productsPopular by viewModel.products.collectAsState()


    Scaffold(
        topBar = { AppTopBar(scope, drawerState) },
        bottomBar = { AppBottomBar(navController) }
    ) { innerPadding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Box(contentAlignment = Alignment.BottomCenter) {
                // 3. Check if the product data is available before trying to display it.
                if (singleProduct != null && singleProduct!!.images.isNotEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(color = Color(0xffFCF3EC))
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color(0xffEBEBEB)),
                            elevation = CardDefaults.elevatedCardElevation(0.dp),
                            modifier = Modifier
                                .width(345.dp)
                                .wrapContentHeight()
                                .padding(top = 20.dp)
                                .background(Color.Transparent, shape = RoundedCornerShape(18.dp))
                                .animateContentSize(tween(1200)),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    DiscountFunction()
                                }


                                // 2. Create a PagerState
                                val pagerState =
                                    rememberPagerState(pageCount = {
                                        singleProduct!!.images.size
                                    })

                                // 3. Implement the HorizontalPager
                                HorizontalPager(
                                    state = pagerState,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 16.dp)
                                        .height(215.dp) // Set a fixed height
                                ) { page ->
                                    // Construct the URL for the image at the current page
                                    val imageUrl =
                                        Constants.BASE_URL + singleProduct!!.images[page].image

                                    AsyncImage(
                                        model = imageUrl,
                                        contentDescription = "Product Image ${page + 1}",
                                        contentScale = ContentScale.Fit, // Use Fit to see the whole image
                                        modifier = Modifier
                                            .padding(horizontal = 16.dp) // Add padding between images
                                            .clip(RoundedCornerShape(16.dp)) // Clip image to have rounded corners
                                            .fillMaxSize()
                                    )
                                }

                                // (Optional) You can add a pager indicator below the pager
                                Row(
                                    Modifier
                                        .height(20.dp)
                                        .fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    repeat(pagerState.pageCount) { iteration ->
                                        val color =
                                            if (pagerState.currentPage == iteration) Color.DarkGray else Color.LightGray
                                        Box(
                                            modifier = Modifier
                                                .padding(2.dp)
                                                .background(color, RoundedCornerShape(2.dp))
                                                .size(10.dp)
                                        )
                                    }
                                }
                                Row(Modifier.fillMaxWidth()) {
                                    Box(
                                        modifier = Modifier
                                            .background(
                                                Color(0xffFFFFFF),
                                                shape = RoundedCornerShape(
                                                    topStart = 12.dp,
                                                    topEnd = 32.dp
                                                )
                                            )
                                    ) {
                                        Row(
                                            Modifier.padding(10.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            BadgedBox(
                                                badge = {
                                                    Box(contentAlignment = Alignment.Center) {
                                                        Badge(
                                                            containerColor = Color.Red,
                                                            contentColor = Color.White,
                                                            modifier = Modifier.size(18.dp)
                                                        )
                                                        Text(
                                                            "12",
                                                            fontSize = 10.sp,
                                                            color = Color.White
                                                        )
                                                    }
                                                },
                                                modifier = Modifier.padding(horizontal = 5.dp)
                                            ) {
                                                Icon(
                                                    painter = painterResource(R.drawable.comment),
                                                    contentDescription = "notification",
                                                    modifier = Modifier.size(27.dp)
                                                )
                                            }
                                            Icon(
                                                painter = painterResource(R.drawable.save),
                                                contentDescription = "",
                                                modifier = Modifier
                                                    .padding(
                                                        start = 10.dp,
                                                        end = 5.dp
                                                    )
                                                    .size(27.dp)
                                            )
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.Center,
                                                modifier = Modifier.padding(horizontal = 5.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Filled.Star,
                                                    contentDescription = "",
                                                    tint = Color.Yellow,
                                                    modifier = Modifier.size(27.dp)
                                                )
                                                Text(
                                                    "4.5", fontSize = 16.sp
                                                )
                                            }
                                            Icon(
                                                painter = painterResource(R.drawable.share),
                                                contentDescription = "",
                                                modifier = Modifier
                                                    .size(29.dp)
                                                    .padding(horizontal = 3.dp)
                                            )
                                        }
                                    }
                                }
                                Box(
                                    modifier = Modifier
                                        .width(345.dp)
                                        .background(
                                            Color.White,
                                            shape = RoundedCornerShape(topEnd = 18.dp)
                                        )
                                ) {
                                    Column {
                                        Text(
                                            text = singleProduct!!.name,
                                            textAlign = TextAlign.Right,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(20.dp),
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        //selecting one or more item to show descriptions & Features & comments and similar products
                                        LazyRow(
                                            Modifier
                                                .padding(horizontal = 5.dp)
                                                .fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            items(itemsForClick.size) { index ->
                                                TextButton(
                                                    onClick = {
                                                        itemSelected[index] = !itemSelected[index]
                                                    },
                                                    modifier = Modifier
                                                        .border(
                                                            1.dp,
                                                            color = if (itemSelected[index]) Color(
                                                                0xffEF472C
                                                            ) else Color.Transparent,
                                                            shape = RoundedCornerShape(16.dp)
                                                        )
                                                        .background(
                                                            color = if (itemSelected[index]) Color(
                                                                0xffFCF3EC
                                                            ) else Color(0xffF8F7F7),
                                                            shape = RoundedCornerShape(16.dp)
                                                        ),
                                                    shape = RoundedCornerShape(16.dp)
                                                ) {
                                                    Text(
                                                        text = itemsForClick[index],
                                                        color = if (itemSelected[index]) Color(
                                                            0xffEF472C
                                                        ) else Color(0xff6F6D6D),
                                                        fontSize = 14.sp,
                                                        fontWeight = FontWeight(600),
                                                    )
                                                }
                                            }
                                        }
                                        Spacer(Modifier.height(10.dp))
                                        if (itemSelected.last()) {
                                            DescriptionFunction(singleProduct)
                                        }
                                        if (itemSelected[2]) {
                                            FeaturesFunction(singleProduct)
                                        }
                                    }
                                }
                            }
                        }
                        Spacer(Modifier.height(35.dp))
                        if (itemSelected[1]) {
                            AddCommentFunction()
                            Text(
                                text = "نظرات کاربران",
                                textAlign = TextAlign.Right,
                                modifier = Modifier
                                    .width(310.dp)
                                    .padding(vertical = 8.dp),
                                fontWeight = FontWeight(700),
                                fontSize = 18.sp
                            )
                            Box(
                                Modifier
                                    .width(320.dp)
                                    .background(Color.White, RoundedCornerShape(18.dp))
                                    .padding(
                                        top = 20.dp,
                                        start = 10.dp,
                                        end = 10.dp,
                                        bottom = 10.dp
                                    )
                            ) {
                                Column {
                                    comments?.forEach { comment ->
                                        UsersCommentsFunction(
                                            name = comment.username,
                                            comment = comment.body,
                                            rate = 4f
                                        )
                                        Spacer(Modifier.height(10.dp))
                                    }
                                }
                            }
                        }
                        if (itemSelected.first()) {
                            Text(
                                text = "محصولات مشابه",
                                textAlign = TextAlign.Right,
                                modifier = Modifier
                                    .width(310.dp)
                                    .padding(vertical = 8.dp),
                                fontWeight = FontWeight(700),
                                fontSize = 18.sp
                            )
                            LazyRow(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 20.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                contentPadding = PaddingValues(top = 10.dp),
                                reverseLayout = true
                            ) {
                                items(productsPopular) { item ->
                                    val imageUrl = Constants.BASE_URL + item.image
                                    MostPopular(
                                        productId = item.id.toString(),
                                        imageUrl = imageUrl,
                                        title = item.name,
                                        price = item.price,
                                        discount = item.discount ?:"",
                                        titleFontSize = 14,
                                        newPriceFontSize = 12,
                                        oldPriceFontSize = 10,
                                        navController = navController
                                    )
                                }
                            }
                        }
                        Spacer(Modifier.height(140.dp))
                    }
                } else {
                    // 4. Show a loading indicator while the data is being fetched.
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                AddToCartFunction()
            }
            AnimatedNavDrawer(drawerState, navController)
        }
    }
}


@Composable
fun AddCommentFunction() {
    var comment by remember {
        mutableStateOf("")
    }
    val rateState = remember {
        mutableStateListOf(false, false, false, false, false)
    }
    Spacer(Modifier.height(23.dp))
    Text(
        text = "ثبت نظر",
        textAlign = TextAlign.Right,
        modifier = Modifier
            .width(310.dp)
            .padding(vertical = 8.dp),
        fontWeight = FontWeight(700),
        fontSize = 18.sp
    )
    TextField(
        value = comment,
        onValueChange = {
            comment = it
        },
        modifier = Modifier
            .width(310.dp)
            .height(110.dp),
        placeholder = {
            Text(
                "نظر خود را وارد کنید",
                color = Color(0xff6F6D6D),
                style = TextStyle(textDirection = TextDirection.Rtl),
                modifier = Modifier.fillMaxWidth()
            )
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        shape = RoundedCornerShape(18.dp),
        textStyle = TextStyle(textDirection = TextDirection.Rtl)
    )
    Row(
        Modifier
            .width(310.dp)
            .padding(vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            modifier = Modifier
                .width(104.dp)
                .background(
                    brush = Brush.linearGradient(
                        listOf(
                            Color(0xffE02508),
                            Color(0xffFE593E)
                        )
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
        ) {
            Text(
                text = "ثبت نظر",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight(700)
            )
        }
        Spacer(Modifier.width(10.dp))
        repeat(5) {
            IconButton(
                onClick = {
                    rateState[it] = !rateState[it]
                },
                modifier = Modifier.size(20.dp)
            ) {
                Icon(
                    imageVector = if (rateState[it]) Icons.Filled.StarRate else Icons.Outlined.StarRate,
                    contentDescription = "",
                    modifier = Modifier.size(20.dp),
                    tint = if (rateState[it]) Color(0xFFFFC003) else Color(0xffB6B0B0)
                )
            }
        }
        Text(
            text = "امتیاز دهید",
            textAlign = TextAlign.Right,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 2.dp),
            fontSize = 18.sp
        )
    }
}



@Composable
fun UsersCommentsFunction(name: String, comment: String, rate: Float) {
    var answer by remember {
        mutableStateOf("")
    }
    Box(
        modifier = Modifier
            .width(310.dp)
            .border(
                width = 1.dp,
                color = Color(0xffA09C9C).copy(.5f),
                shape = RoundedCornerShape(14.dp)
            )
            .animateContentSize(tween(1200))
            .padding(5.dp)
    ) {
        Column(Modifier.fillMaxSize()) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.StarRate,
                    contentDescription = "",
                    tint = Color.Yellow,
                    modifier = Modifier.weight(.1f)
                )
                Text(
                    text = "$rate",
                    fontWeight = FontWeight(700),
                    fontSize = 20.sp,
                    color = Color.Black,
                    modifier = Modifier.weight(.2f)
                )
                Text(
                    text = name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Right,
                    modifier = Modifier.weight(.8f)
                )
            }
            Spacer(Modifier.height(20.dp))

            Text(
                text = comment,
                fontSize = 16.sp,
                fontWeight = FontWeight(700),
                color = Color(0xFF808080),
                textAlign = TextAlign.Right,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
            )
            TextField(
                value = answer,
                onValueChange = { answer = it },
                placeholder = {
                    Text(
                        text = "پاسخ خود را وارد کنید",
                        textAlign = TextAlign.Right,
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(6.dp),
                shape = RoundedCornerShape(18.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xffF8F7F7),
                    unfocusedContainerColor = Color(0xffF8F7F7),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
            if (answer.trim().isNotEmpty()) {
                Button(
                    onClick = {},
                    modifier = Modifier
                        .border(color = Color.Red, shape = RoundedCornerShape(14.dp), width = 1.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                ) {
                    Text(
                        text = "ارسال پاسخ",
                        fontWeight = FontWeight(700),
                        color = Color.Red,
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}


@Composable
fun FeaturesFunction(singleProduct: SingleProduct?) {
    Text(
        text = "ویژگی ها",
        textAlign = TextAlign.Right,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold
    )
    Spacer(Modifier.height(10.dp))
    Text(
        text = singleProduct?.feature ?: ("وزن خالص :" + " " + "340 گرم"),
        textAlign = TextAlign.Right,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .background(color = Color(0xffF8F7F7), shape = RoundedCornerShape(14.dp))
            .padding(10.dp),
        fontSize = 18.sp,
        color = Color(0xff333333),
        fontWeight = FontWeight(500)
    )
    Text(
        text = "وزن با بسته بندی:" + " " + "400 گرم",
        textAlign = TextAlign.Right,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .background(color = Color.Transparent, shape = RoundedCornerShape(14.dp))
            .padding(10.dp),
        fontSize = 18.sp,
        color = Color(0xff333333),
        fontWeight = FontWeight(500)
    )
    Text(
        text = "وزن خالص :" + " " + "340 گرم",
        textAlign = TextAlign.Right,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .background(color = Color(0xffF8F7F7), shape = RoundedCornerShape(14.dp))
            .padding(10.dp),
        fontSize = 18.sp,
        color = Color(0xff333333),
        fontWeight = FontWeight(500)
    )
    Text(
        text = "وزن با بسته بندی:" + " " + "400 گرم",
        textAlign = TextAlign.Right,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(10.dp),
        fontSize = 18.sp,
        color = Color(0xff333333),
        fontWeight = FontWeight(500)
    )
    Spacer(Modifier.height(10.dp))
}

@Composable
fun DescriptionFunction(singleProduct: SingleProduct?) {
    Text(
        text = "توضیحات",
        textAlign = TextAlign.Right,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold
    )
    Text(
        text = singleProduct?.description ?:("با توجه به تفاوت رنگ\u200Cها در صفحه نمایش دستگاه\u200Cهای"),
        textAlign = TextAlign.Right,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        fontSize = 15.sp
    )
    Text(
        text = "مختلف، ممکن است رنگ محصولات در تصویر تا 20٪ با",
        textAlign = TextAlign.Right,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        fontSize = 15.sp
    )
    Text(
        text = "واقعیت متفاوت باشددارای 5رنگ جذاب.تمام نخ",
        textAlign = TextAlign.Right,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        fontSize = 16.sp
    )
    Text(
        text = "پنبه.پارچه پیراهن کشمیر.دم دست و پایین بلوز",
        textAlign = TextAlign.Right,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        fontSize = 16.sp
    )
    Text(
        text = "M & 4xl" + " " + ": کشباف ، سایزبندی",
        textAlign = TextAlign.Right,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, bottom = 10.dp),
        fontSize = 16.sp
    )
}


@Composable
fun DiscountFunction() {
    Box(
        modifier = Modifier
            .padding(top = 20.dp)
            .width(50.dp)
            .height(27.dp)
            .background(
                brush = Brush.linearGradient(
                    listOf(
                        Color(0xffFD583D),
                        Color(0xffE32A0D),
                    )
                ),
                shape = RoundedCornerShape(
                    topStart = 10.dp,
                    bottomStart = 10.dp
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "10 %",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight(800),
        )
    }
}

@Composable
fun AddToCartFunction() {
    var count by remember {
        mutableIntStateOf(0)
    }
    Box(
        modifier = Modifier
            .padding(start = 12.dp, end = 12.dp, bottom = 8.dp)
            .fillMaxWidth()
            .background(
                color = Color(0xffFCF3EC).copy(.9f),
                shape = RoundedCornerShape(18.dp)
            )
    ) {
        Column {
            Row(
                modifier = Modifier
                    .padding(horizontal = 20.dp, vertical = 15.dp)
                    .fillMaxWidth()
                    .padding(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "1,550,000 تومان",
                    fontSize = 20.sp,
                    fontWeight = FontWeight(600),
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Text(
                    text = "2,000,000",
                    fontSize = 20.sp,
                    fontWeight = FontWeight(600),
                    modifier = Modifier.padding(horizontal = 20.dp),
                    color = Color(0xff6F6D6D),
                    textDecoration = TextDecoration.LineThrough
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    modifier = Modifier.background(
                        brush = Brush.linearGradient(
                            listOf(
                                Color(0xffE02508),
                                Color(0xffFE593E)
                            )
                        ),
                        shape = RoundedCornerShape(16.dp)
                    )
                ) {
                    Text(
                        text = "افزودن به سبد خرید",
                        color = Color.White,
                        fontWeight = FontWeight(600),
                        fontSize = 20.sp
                    )
                }
                Spacer(Modifier.width(10.dp))
                Button(
                    onClick = { if (count > 0) count-- },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        "-",
                        fontSize = 29.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
                Spacer(Modifier.width(10.dp))
                Text(
                    "$count",
                    fontSize = 24.sp,
                    fontWeight = FontWeight(600)
                )
                Spacer(Modifier.width(10.dp))
                Button(
                    onClick = { count++ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "+",
                        fontSize = 29.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Green
                    )
                }
            }
        }
    }
}
