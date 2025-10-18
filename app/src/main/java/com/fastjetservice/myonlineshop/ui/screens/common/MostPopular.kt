package com.fastjetservice.myonlineshop.ui.screens.common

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.fastjetservice.myonlineshop.ui.navigation.Screens

@Composable
fun MostPopular(
    imgId: Int,
    title: String,
    oldPrice: String,
    newPrice: String,
    discount: String,
    hasDiscount: Boolean,
    titleFontSize: Int = 16,
    newPriceFontSize: Int = 12,
    oldPriceFontSize: Int = 10,
    navController: NavController,
    isBookMarked: Boolean = false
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
