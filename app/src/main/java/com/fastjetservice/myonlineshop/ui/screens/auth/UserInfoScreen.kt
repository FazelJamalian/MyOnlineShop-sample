package com.fastjetservice.myonlineshop.ui.screens.auth

import android.widget.Toast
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.ui.navigation.Screens
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun UserInfoScreen(
    navController: NavController,
    viewModel: AuthViewModel = hiltViewModel(),
    email: String
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    var fullName by remember {
        mutableStateOf("")
    }
    LaunchedEffect(Unit) {
        fullName = viewModel.getUserName(email).message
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
            text = "نام و نام خانوادگی :",
            textAlign = TextAlign.Right,
            style = TextStyle(textDirection = TextDirection.Rtl),
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 26.dp, start = 23.dp, top = 60.dp),
            fontSize = 26.sp,
            fontWeight = FontWeight(700)
        )
        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            placeholder = {
                Text(
                    "نام و نام خانوادگی خود را وارد کنید ",
                    textAlign = TextAlign.Right,
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 16.sp,
                    fontWeight = FontWeight(700)
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 23.dp, start = 23.dp, top = 10.dp),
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
                focusedPlaceholderColor = Color.Black,
                unfocusedPlaceholderColor = Color.LightGray
            )
        )
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, start = 24.dp, end = 24.dp, bottom = 10.dp)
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
                if (fullName.isNotEmpty()) {
                    scope.launch {
                        val setName = viewModel.setUserName(email = email, name = fullName)
                        Toast.makeText(ctx, setName.message, Toast.LENGTH_SHORT).show()
                        delay(2000)
                    }
                    navController.navigate(Screens.Home.route) {
                        popUpTo(Screens.Home.route) { inclusive = true }
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
        ) {
            Text(
                text = "ثبت اطلاعات",
                fontSize = 26.sp,
                fontWeight = FontWeight(700),
                color = Color.White
            )
        }

    }
}
