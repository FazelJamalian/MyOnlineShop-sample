package com.fastjetservice.myonlineshop.ui.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.MarqueeAnimationMode
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.StarRate
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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

@Preview(showBackground = true)
@Composable
fun MyExperienceShoppingScreenPreview() { // Create a new Preview function
    val previewNavController = rememberNavController()
    MyExperienceShoppingScreen(navController = previewNavController)
}

@Composable
fun MyExperienceShoppingScreen(navController: NavController) {
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val myExperiencesShoppingItems = listOf(
        MyExperiencesModal(
            date = "1402/7/26",
            orderCode = 12364,
            title = " ست سویشرت و شلوار مردانه ست سویشرت و شلوار مردانه",
            price = "1،550،000 تومان",
            rate = "4.5",
            imgId = R.drawable.productimage,
            comment = ""
        ),
        MyExperiencesModal(
            date = "1402/7/26",
            orderCode = 12364,
            title = "ست سویشرت و شلوار مردانه",
            price = "1،550،000 تومان",
            rate = "3.5",
            imgId = R.drawable.two,
            comment = ",ست سویشرت و شلوار مردانه ست سویشرت و شلوار مردانه ,ست سویشرت و شلوار مردانه"
        ),
        MyExperiencesModal(
            date = "1402/7/26",
            orderCode = 12364,
            title = "ست سویشرت و شلوار مردانه",
            price = "1،550،000 تومان",
            rate = "4",
            imgId = R.drawable.three,
            comment = ",ست سویشرت و شلوار مردانه ست سویشرت و شلوار مردانه ,ست سویشرت و شلوار مردانه"
        ),
        MyExperiencesModal(
            date = "1402/7/26",
            orderCode = 12364,
            title = "ست سویشرت و شلوار مردانه",
            price = "1،550،000 تومان",
            rate = "",
            imgId = R.drawable.four,
            comment = ""
        )
    )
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
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .shadow(
                            20.dp,
                            shape = RoundedCornerShape(bottomEnd = 24.dp, bottomStart = 20.dp),
                        )
                        .background(
                            brush = Brush.linearGradient(
                                listOf(
                                    Color(0xffE32A0D), Color(0xffFD937F)
                                )
                            ), shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                        )
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.End,
                    ) {
                        Text(
                            text = "شایان عظیمی طبس",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = "09384742335",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                    Image(
                        painter = painterResource(R.drawable.profile1),
                        contentDescription = "",
                        modifier = Modifier.size(100.dp)
                    )
                }
                Spacer(Modifier.height(20.dp))
                Text(
                    text = "تجربه های خرید من",
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                )
                Spacer(Modifier.height(20.dp))
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(myExperiencesShoppingItems) { item ->
                        MyExperienceShoppingItemUi(
                            date = item.date,
                            orderCode = item.orderCode,
                            title = item.title,
                            rate = item.rate,
                            price = item.price,
                            imgId = item.imgId,
                            comment = item.comment
                        )
                        Spacer(Modifier.height(10.dp))
                    }
                }
            }
            AnimatedNavDrawer(drawerState, navController)
        }
    }
}

@Composable
fun MyExperienceShoppingItemUi(
    date: String,
    orderCode: Int,
    title: String,
    rate: String,
    price: String,
    imgId: Int,
    comment: String
) {
    Box(
        modifier = Modifier
            .width(320.dp)
            .background(color = Color.White, shape = RoundedCornerShape(18.dp))
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                Column(
                    Modifier
                        .padding(5.dp)
                        .weight(2f)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = date,
                            fontSize = 12.sp,
                            color = Color(0xff6F6D6D),
                            fontWeight = FontWeight(400)
                        )
                        Text(
                            text = "$orderCode : کد سفارش",
                            fontSize = 12.sp,
                            color = Color(0xff6F6D6D),
                            fontWeight = FontWeight(500)
                        )
                    }
                    Spacer(Modifier.height(5.dp))
                    Text(
                        text = title,
                        fontSize = 12.sp,
                        color = Color.Black,
                        fontWeight = FontWeight(500),
                        textAlign = TextAlign.Right,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 3.dp)
                            .basicMarquee(),
                        maxLines = 1
                    )
                    Spacer(Modifier.height(15.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row {
                            if (rate.trim().isNotEmpty()) {
                                Text(
                                    text = rate,
                                    fontSize = 12.sp,
                                    color = Color.DarkGray,
                                    fontWeight = FontWeight(500),
                                )
                                Icon(
                                    imageVector = Icons.Default.StarRate,
                                    contentDescription = "",
                                    tint = Color.Yellow
                                )
                            } else {
                                Text(
                                    text = "ثبت نظر",
                                    fontSize = 12.sp,
                                    color = Color.Red,
                                    fontWeight = FontWeight(500),
                                )
                            }
                        }
                        Text(
                            text = price,
                            fontSize = 12.sp,
                            color = Color.Black,
                            fontWeight = FontWeight(500)
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .padding(5.dp)
                        .width(94.dp)
                        .height(88.dp)
                        .weight(1f)
                        .background(color = Color(0xffEBEBEB), shape = RoundedCornerShape(18.dp))
                        .padding(5.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(imgId),
                        contentDescription = title
                    )
                }
            }
            if (comment.trim().isNotEmpty()) {
                Text(
                    text = comment,
                    fontSize = 12.sp,
                    color = Color.Black,
                    fontWeight = FontWeight(500),
                    textAlign = TextAlign.Right,
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .basicMarquee(animationMode = MarqueeAnimationMode.Immediately),
                    maxLines = 1
                )
            }
        }
    }
}

data class MyExperiencesModal(
    val date: String,
    val orderCode: Int,
    val title: String,
    val rate: String,
    val price: String,
    val imgId: Int,
    val comment: String
)