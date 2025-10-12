package com.fastjetservice.myonlineshop.ui.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.RemoveRedEye
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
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
fun ChangingPassScreenPreview() { // Create a new Preview function
    val previewNavController = rememberNavController()
    ChangingPassScreen(navController = previewNavController)
}

@Composable
fun ChangingPassScreen(navController: NavController) {
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val items = listOf(
        "رمز عبور فعلی",
        "رمز عبور جدید",
        "تکرار رمز عبور جدید"
    )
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
                Modifier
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
                    text = "تغییر رمز",
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "در انتخاب رمز عبور موارد زیر را در نظر بگیرید:\n" +
                            "رمز عبور باید خداقل 8 کارکتر باشد\n" +
                            "شامل حروف و عدد باشد\n" +
                            "شامل علامت باشد(!@#$%)\n" +
                            "از حروف بزرگ و کوچک استفاده شود.",
                    fontSize = 16.sp,
                    fontWeight = FontWeight(500),
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    color = Color.DarkGray
                )
                Spacer(Modifier.height(10.dp))
                items.forEach { item ->
                    PasswordTextField(item)
                    Spacer(Modifier.height(10.dp))
                }
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    modifier = Modifier
                        .padding(bottom = 10.dp)
                        .width(320.dp)
                        .background(
                            shape = RoundedCornerShape(18.dp), brush = Brush.linearGradient(
                                listOf(
                                    Color(0xffE02508),
                                    Color(0xFFFA6D59)
                                )
                            )
                        )
                ) {
                    Text(
                        text = "تغییر رمز عبور",
                        fontSize = 18.sp,
                        color = Color.White,
                        fontWeight = FontWeight(500)
                    )
                }
            }
            AnimatedNavDrawer(drawerState, navController)
        }
    }
}

@Composable
fun PasswordTextField(title: String) {
    var passValue by remember {
        mutableStateOf("")
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = TextStyle(textDirection = TextDirection.Rtl),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .weight(10f)
        )
        Icon(
            imageVector = Icons.Filled.Star,
            tint = Color.Red,
            contentDescription = "",
            modifier = Modifier
                .size(10.dp)
                .weight(.3f)
        )
    }
    Spacer(Modifier.height(10.dp))
    TextField(
        value = passValue,
        onValueChange = { passValue = it },
        placeholder = {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight(500),
                modifier = Modifier.fillMaxWidth(),
                style = TextStyle(textDirection = TextDirection.Rtl)
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Outlined.RemoveRedEye,
                contentDescription = "",
                tint = Color.LightGray,
                modifier = Modifier.size(20.dp)
            )
        },
        modifier = Modifier.width(320.dp),
        shape = RoundedCornerShape(18.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedPlaceholderColor = Color.DarkGray,
            unfocusedPlaceholderColor = Color.LightGray,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent
        ),
        textStyle = TextStyle(textDirection = TextDirection.Rtl)
    )
}