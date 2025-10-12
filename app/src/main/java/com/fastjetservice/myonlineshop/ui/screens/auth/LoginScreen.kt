package com.fastjetservice.myonlineshop.ui.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.ui.navigation.Screens

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() { // Create a new Preview function
    val previewNavController = rememberNavController()
    LoginScreen(navController = previewNavController)
}

@Composable
fun LoginScreen(navController: NavController, viewModel: AuthViewModel = hiltViewModel()) {
    var emailValue by remember {
        mutableStateOf("")
    }
    var isError by remember {
        mutableStateOf(false)
    }
    var errorText by remember {
        mutableStateOf("")
    }



    if (emailValue.isNotEmpty()) {
        isError = false
        errorText = ""
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xffFCF3EC)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(100.dp))
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "logo online shop",
            modifier = Modifier
                .width(159.dp)
                .height(132.dp)
                .padding(bottom = 5.dp)
        )
        Image(
            painter = painterResource(R.drawable.online),
            contentDescription = "logo online shop",
            modifier = Modifier
                .width(198.dp)
                .height(38.dp)
        )
        Row {
            Text(
                "آنلاین شاپ",
                fontSize = 24.sp,
                color = Color(0xffEF472C),
                fontWeight = FontWeight(800),
            )
            Text(
                "فروشگاه اینترنتی",
                fontSize = 24.sp,
                color = Color.Black,
                fontWeight = FontWeight(800)
            )
        }
        Text(
            text = "جهت ورود به فروشگاه اینترنتی آنلاین شاپ ایمیل خود را در کادر زیر وارد کرده و کد ارسالی به ایمیل خود را در مرحله بعد وارد کنید.",
            fontSize = 20.sp,
            textAlign = TextAlign.Right,
            modifier = Modifier.padding(top = 60.dp, end = 16.dp, start = 16.dp),
            style = TextStyle(textDirection = TextDirection.Rtl),
            fontWeight = FontWeight(400)
        )
        Text(
            text = "ایمیل:",
            textAlign = TextAlign.Right,
            style = TextStyle(textDirection = TextDirection.Rtl),
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 26.dp, start = 23.dp, top = 30.dp),
            fontSize = 26.sp,
            fontWeight = FontWeight(700)
        )
        OutlinedTextField(
            value = emailValue,
            onValueChange = { emailValue = it },
            placeholder = {
                Text(
                    "ایمیل خود را وارد کنید:",
                    textAlign = TextAlign.Right,
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.LightGray,
                    fontSize = 16.sp,
                    fontWeight = FontWeight(700)
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 23.dp, start = 23.dp),
            textStyle = TextStyle(
                textDirection = TextDirection.Rtl,
                textAlign = TextAlign.Right
            ),
            shape = RoundedCornerShape(14.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.LightGray,
                errorIndicatorColor = Color.Red,
                errorContainerColor = Color.White,
                errorSupportingTextColor = Color.Red,
            ),
            isError = isError,
            supportingText = {
                Text(
                    text = errorText,
                    fontSize = 18.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Right,
                    style = TextStyle(textDirection = TextDirection.Rtl)
                )
            }
        )
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .background(
                    brush = Brush.linearGradient(
                        listOf(
                            Color(0XffFE593E),
                            Color(0xffE02508)
                        )
                    ),
                    shape = RoundedCornerShape(14.dp)
                ),
            onClick = {
                if (emailValue.isNotEmpty()) {
                    navController.navigate(Screens.OTP.paramsWithArgs(emailValue))
                    isError = false
                    errorText = ""
                } else {
                    isError = true
                    errorText = "ایمیل نباید خالی باشد."
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
        ) {
            Text(
                text = "تایید و ادامه",
                fontSize = 26.sp,
                fontWeight = FontWeight(700),
                color = Color.White
            )
        }
    }
}