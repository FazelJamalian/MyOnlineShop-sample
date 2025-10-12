package com.fastjetservice.myonlineshop.ui.screens.cart

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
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
fun MyAddressScreenPreview() { // Create a new Preview function
    val previewNavController = rememberNavController()
    MyAddressScreen(navController = previewNavController)
}

@Composable
fun MyAddressScreen(navController: NavController) {
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val userAddressList = remember {
        mutableStateListOf<UserAddressInfo>(
            UserAddressInfo(
                name = "شایان عظیمی طبس",
                address = "تربت جام - شهرداری-مفتح5/7",
                postCode = "1111111111",
                phoneNumber = "09384740235"
            ),
            UserAddressInfo(
                name = "شایان عظیمی طبس",
                address = "تربت جام - شهرداری-مفتح5/7",
                postCode = "1111111111",
                phoneNumber = "09384740235"
            ),
            UserAddressInfo(
                name = "شایان عظیمی طبس",
                address = "تربت جام - شهرداری-مفتح5/7",
                postCode = "1111111111",
                phoneNumber = "09384740235"
            ),
            UserAddressInfo(
                name = "شایان عظیمی طبس",
                address = "تربت جام - شهرداری-مفتح5/7",
                postCode = "1111111111",
                phoneNumber = "09384740235"
            ),
        )
    }
    Scaffold(
        topBar = { AppTopBar(scope, drawerState) },
        bottomBar = { AppBottomBar(navController) }
    ) { innerPadding ->

        Box(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(color = Color(0xffFCF3EC))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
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
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    text = "آدرس های من",
                    fontSize = 20.sp,
                    fontWeight = FontWeight(700),
                    textAlign = TextAlign.End,
                    style = TextStyle(textDirection = TextDirection.Rtl)
                )
                Spacer(Modifier.height(10.dp))
                userAddressList.forEach { item ->
                    MyAddressUi(
                        name = item.name,
                        address = item.address,
                        postCode = item.postCode,
                        phoneNumber = item.phoneNumber
                    )
                }
                Button(
                    onClick = {},
                    modifier = Modifier
                        .padding(vertical = 20.dp)
                        .width(320.dp)
                        .background(Color.Transparent)
                        .border(width = 1.dp, shape = RoundedCornerShape(14.dp), color = Color.Red),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                ) {
                    Text(
                        "ثبت آدرس جدید",
                        color = Color.Red
                    )
                }
            }
            AnimatedNavDrawer(drawerState, navController)

        }
    }
}

data class UserAddressInfo(
    val name: String,
    val address: String,
    val postCode: String,
    val phoneNumber: String
)

@Composable
fun MyAddressUi(name: String, address: String, postCode: String, phoneNumber: String) {
    var stateOfClick by remember {
        mutableStateOf(false)
    }
    val infoList = listOf("گیرنده :", "آدرس :", "کد پستی :", "شماره همراه :")
    Box(
        Modifier
            .width(320.dp)
            .height(200.dp)
            .padding(vertical = 5.dp)
            .background(Color.White, shape = RoundedCornerShape(18.dp))
            .border(
                1.dp,
                shape = RoundedCornerShape(18.dp),
                color = if (stateOfClick) Color(0xffEF472C) else Color.Transparent
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            infoList.forEach { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 5.dp, vertical = 5.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when (item) {
                            "گیرنده :" -> name
                            "آدرس :" -> address
                            "کد پستی :" -> postCode
                            "شماره همراه :" -> phoneNumber
                            else -> ""
                        },
                        fontSize = 14.sp,
                        fontWeight = FontWeight(500),
                        textAlign = TextAlign.End,
                        style = TextStyle(textDirection = TextDirection.Rtl),
                        color = Color(0xff6F6D6D)
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = item,
                        fontSize = 14.sp,
                        fontWeight = FontWeight(500),
                        textAlign = TextAlign.End,
                        style = TextStyle(textDirection = TextDirection.Rtl),
                        color = Color.Black
                    )
                }
            }
            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                thickness = 1.dp,
                color = Color(0xFF8D8D8D)
            )
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.width(80.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray.copy(.3f))
                ) {
                    Text(
                        text = "حذف",
                        fontSize = 12.sp,
                        fontWeight = FontWeight(500),
                        textAlign = TextAlign.End,
                        style = TextStyle(textDirection = TextDirection.Rtl),
                        color = Color(0xff6F6D6D)
                    )
                }
                Spacer(Modifier.padding(horizontal = 5.dp))
                Button(
                    onClick = {},
                    modifier = Modifier.width(84.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xffEF472C).copy(.2f))
                ) {
                    Text(
                        text = "ویرایش",
                        fontSize = 12.sp,
                        fontWeight = FontWeight(500),
                        textAlign = TextAlign.End,
                        style = TextStyle(textDirection = TextDirection.Rtl),
                        color = Color(0xffEF472C)
                    )
                }
                Spacer(Modifier.padding(horizontal = 5.dp))
                Text(
                    text = "آدرس پیشفرض",
                    fontSize = 12.sp,
                    fontWeight = FontWeight(500),
                    textAlign = TextAlign.End,
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    color = Color.Black
                )
                Spacer(Modifier.width(5.dp))
                Box(
                    Modifier
                        .size(15.dp)
                        .background(
                            if (stateOfClick) Color(0xffEF472C).copy(.5f) else Color.Transparent,
                            shape = CircleShape
                        )
                        .border(width = 1.dp, shape = CircleShape, color = Color.Black)
                        .clickable { stateOfClick = !stateOfClick }
                )
            }

        }
    }
}