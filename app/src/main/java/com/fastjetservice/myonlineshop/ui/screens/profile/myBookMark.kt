package com.fastjetservice.myonlineshop.ui.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DrawerValue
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.ui.screens.products.MostPopular
import com.fastjetservice.myonlineshop.ui.screens.products.ProductPopular
import com.fastjetservice.myonlineshop.ui.screens.common.AnimatedNavDrawer
import com.fastjetservice.myonlineshop.ui.screens.common.AppBottomBar
import com.fastjetservice.myonlineshop.ui.screens.common.AppTopBar

@Preview(showBackground = true)
@Composable
fun MyBookMarksScreenPreview() { // Create a new Preview function
    val previewNavController = rememberNavController()
    MyBookMarksScreen(navController = previewNavController)
}

@Composable
fun MyBookMarksScreen(navController: NavController) {

    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val productsPopular = listOf(
        ProductPopular(
            imgId = R.drawable.setswishirtshalvar,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000",
            isBookMarked = true
        ),
        ProductPopular(
            imgId = R.drawable.manshirt,
            title = "مانتو بافت زنانه اچ اند ام",
            discount = "10%",
            oldPrice = "2،000،000 ",
            newPrice = "1،550،000",
            hasDiscount = true,
            isBookMarked = true
        ),
        ProductPopular(
            imgId = R.drawable.women,
            title = "مانتو زنانه پروت",
            discount = "",
            oldPrice = "6,300,000",
            newPrice = "5,760,000",
            isBookMarked = true
        ),
        ProductPopular(
            imgId = R.drawable.setswishirtshalvar,
            title = "ست سویشرت شلوار مردانه",
            discount = "10$",
            oldPrice = "2,000,000",
            newPrice = "1,550,000",
            hasDiscount = true,
            isBookMarked = true
        ),
        ProductPopular(
            imgId = R.drawable.four,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000",
            isBookMarked = true
        ),
        ProductPopular(
            imgId = R.drawable.three,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000",
            isBookMarked = true
        )
    )

    Scaffold(
        topBar = { AppTopBar(scope, drawerState) },
        bottomBar = { AppBottomBar(navController) }
    ) { innerPadding ->
        Box(Modifier
            .fillMaxSize()
            .padding(innerPadding)) {
            Column(
                Modifier
                    .fillMaxSize()
                    .background(color = Color(0xffFCF3EC))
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
                                    Color(0xffE32A0D),
                                    Color(0xffFD937F)
                                )
                            ),
                            shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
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
                        modifier = Modifier
                            .size(100.dp)
                    )
                }
                Spacer(Modifier.height(5.dp))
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