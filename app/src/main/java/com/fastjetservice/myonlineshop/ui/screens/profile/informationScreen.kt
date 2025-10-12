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
import androidx.compose.material.icons.filled.PermIdentity
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.graphics.vector.ImageVector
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
fun InformationScreenPreview() { // Create a new Preview function
    val previewNavController = rememberNavController()
    InformationScreen(navController = previewNavController)
}

@Composable
fun InformationScreen(navController: NavController) {
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    Scaffold(
        topBar = { AppTopBar(scope, drawerState) },
        bottomBar = { AppBottomBar(navController) }
    ) { innerPadding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                Modifier
                    .fillMaxSize()
                    .background(color = Color(0xffFCF3EC))
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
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
                ) {
                    Column {
                        Text(
                            text = "پروفایل کاربری",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp),
                            textAlign = TextAlign.Center,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Row(
                            Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(R.drawable.edit),
                                contentDescription = "",
                                modifier = Modifier.size(35.dp)
                            )
                            Spacer(Modifier.width(20.dp))
                            Image(
                                painter = painterResource(R.drawable.profile1),
                                contentDescription = "",
                                modifier = Modifier.size(115.dp)
                            )
                            Spacer(Modifier.width(20.dp))
                            Image(
                                painter = painterResource(R.drawable.camera),
                                contentDescription = "",
                                modifier = Modifier.size(35.dp)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(20.dp))
                Text(
                    text = "نام و نام خانوادگی :",
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                )
                Spacer(Modifier.height(8.dp))
                InformationTextField(Icons.Default.PermIdentity)
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "شماره همراه :",
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                )
                Spacer(Modifier.height(8.dp))
                InformationTextField(Icons.Outlined.Phone)
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "ایمیل :",
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                )
                Spacer(Modifier.height(8.dp))
                InformationTextField(Icons.Outlined.Email)
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "تاریخ تولد :",
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                )
                Spacer(Modifier.height(8.dp))
                InformationTextField(Icons.Outlined.CalendarMonth)
                Spacer(Modifier.height(15.dp))
                Text(
                    text = "جنسیت :",
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                )
                Spacer(Modifier.height(8.dp))
                GenderRadio()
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
fun InformationTextField(leadingIcon: ImageVector) {
    var passValue by remember {
        mutableStateOf("")
    }
    Spacer(Modifier.height(10.dp))
    TextField(
        value = passValue,
        onValueChange = { passValue = it },
        leadingIcon = {
            Icon(
                imageVector = leadingIcon,
                contentDescription = "",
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
            errorIndicatorColor = Color.Transparent,
            focusedLeadingIconColor = Color.DarkGray,
            unfocusedLeadingIconColor = Color.LightGray
        ),
        textStyle = TextStyle(textDirection = TextDirection.Rtl)
    )
}

@Composable
fun GenderRadio() {
    val selectedRadioStatus = remember { mutableStateListOf(false, false) }
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "آقا")
        Spacer(Modifier.width(8.dp))
        RadioButton(
            selected = selectedRadioStatus[0],
            onClick = {
                selectedRadioStatus[1] = false
                selectedRadioStatus[0] = !selectedRadioStatus[0]
            },
            colors = RadioButtonDefaults.colors(
                selectedColor = Color.Red,
                unselectedColor = Color.White
            ),
            modifier = Modifier.size(40.dp)
        )
        Spacer(Modifier.width(15.dp))
        Text(text = "خانم")
        Spacer(Modifier.width(8.dp))
        RadioButton(
            selected = selectedRadioStatus[1],
            onClick = {
                selectedRadioStatus[0] = false
                selectedRadioStatus[1] = !selectedRadioStatus[1]
            },
            colors = RadioButtonDefaults.colors(
                selectedColor = Color.Red,
                unselectedColor = Color.White,
            ),
            modifier = Modifier.size(40.dp)
        )
    }
}