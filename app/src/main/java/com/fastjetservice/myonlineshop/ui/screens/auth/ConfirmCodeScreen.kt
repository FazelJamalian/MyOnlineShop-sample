package com.fastjetservice.myonlineshop.ui.screens.auth

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.rememberLottieComposition
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.ui.navigation.Screens
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun ConfirmCodeScreen(
    navController: NavController,
    viewModel: AuthViewModel = hiltViewModel(),
    email: String,
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    var countDownState by remember { mutableStateOf(true) }

    var confirmCodeValue by remember {
        mutableStateOf("")
    }
    var isErrorConfirmCode by remember {
        mutableStateOf(false)
    }
    var sZero by remember {
        mutableStateOf("")
    }
    var second by remember {
        mutableIntStateOf(59)
    }
    var minute by remember {
        mutableIntStateOf(1)
    }
    var supportingText by remember {
        mutableStateOf("")
    }
    if (confirmCodeValue.isNotEmpty()) {
        isErrorConfirmCode = false
        supportingText = ""
    }

    var showDialog by remember {
        mutableStateOf(false)
    }


    val serverOtp by viewModel.otpCode.collectAsState()

// And use it in your toast message for debugging
    LaunchedEffect(serverOtp) {
        if (serverOtp.isNotEmpty()) {
            Toast.makeText(ctx, "ServerOTP: $serverOtp", Toast.LENGTH_LONG).show()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.requestOtp(email)
    }


    // تایمر معکوس برای ارسال مجدد کد
    LaunchedEffect(countDownState) {
        // Only run the timer if countDownState is true
        if (countDownState) {
            // The loop should depend on countDownState, not just the seconds
            while (countDownState && (minute > 0 || second > 0)) {
                delay(1000)

                if (second > 0) {
                    second--
                } else if (minute > 0) {
                    minute--
                    second = 59
                }

                // Check if the timer should stop
                if (minute == 0 && second == 0) {
                    countDownState = false
                }
            }
        }
    }

    sZero = if (second < 10) "0" else ""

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
            text = "کد تایید :",
            textAlign = TextAlign.Right,
            style = TextStyle(textDirection = TextDirection.Rtl),
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 26.dp, start = 23.dp, top = 60.dp),
            fontSize = 26.sp,
            fontWeight = FontWeight(700)
        )
        Text(
            text = " کد 4 رقمی ارسال شده به ایمیل $email را وارد کنید.",
            fontSize = 16.sp,
            textAlign = TextAlign.Right,
            modifier = Modifier.padding(end = 26.dp, start = 16.dp, bottom = 16.dp),
            style = TextStyle(textDirection = TextDirection.Rtl),
            fontWeight = FontWeight(400),
            color = Color(0xff6F6D6D)
        )
        OutlinedTextField(
            value = confirmCodeValue,
            onValueChange = { confirmCodeValue = it },
            placeholder = {
                Text(
                    "کد تایید خود را وارد کنید ",
                    textAlign = TextAlign.Right,
                    style = TextStyle(textDirection = TextDirection.Rtl),
                    modifier = Modifier.fillMaxWidth(),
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
                errorLeadingIconColor = Color.Red,
                focusedLeadingIconColor = Color(0xff6F6D6D),
                focusedPlaceholderColor = Color(0xff6F6D6D)
            ),
            leadingIcon = {
                Text(
                    modifier = Modifier
                        .padding(start = 10.dp)
                        .width(74.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(color = Color(0xffFCF3EC))
                        .padding(10.dp),
                    text = "$minute : $sZero$second",
                    textAlign = TextAlign.Center,
                )
            },
            isError = isErrorConfirmCode,
            supportingText = {
                Text(
                    text = supportingText,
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
                if (confirmCodeValue.isEmpty()) {
                    isErrorConfirmCode = true
                    supportingText = "کد تایید را وارد کنید ."
                } else {
//                    countDownState = false // Stop the timer
//                    minute = 0
//                    second = 0
                    showDialog = true // 1. Show the dialog immediately
                    scope.launch { // Launches on a background thread by default
                        delay(1000) // 2. Wait for the delay on the background thread

                        // 3. Perform the API call on the background thread
                        val verifyResult =
                            viewModel.verifyOtp(
                                email = email,
                                code = confirmCodeValue
                            )

                        // 4. Switch context back to the Main thread to update the UI
                        withContext(Dispatchers.Main) {
                            println("verifyResult: ${verifyResult.success}")
                            println("verifyResult: ${verifyResult.message}")
                            // 5. Now, handle the result on the Main thread
                            if (verifyResult.success) {

// paramsWithArgs(emailValue)
                                // On success, navigate. This is now safe.
                                navController.navigate(Screens.UserInfo.paramsWithArgs(email)) {
                                    // Clear the back stack up to the Login screen
                                    popUpTo(Screens.Login.route) {
                                        inclusive = true
                                    }
                                }

                            } else {
                                showDialog = false // Hide the dialog
                                // On failure, show the toast. This is also safe.
                                Toast.makeText(ctx, verifyResult.message, Toast.LENGTH_LONG).show()
                            }
//                            showDialog = false // Hide the dialog
                        }
                    }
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
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "",
                modifier = Modifier.padding(end = 10.dp),
                tint = Color(0xff333333)
            )
            Text(
                "ویرایش ایمیل",
                fontSize = 18.sp,
                fontWeight = FontWeight(600),
                color = Color(0xff333333),
                modifier = Modifier
                    .weight(0.6f)
                    .clickable {
                        navController.navigate(
                            Screens.Login.route
                        ) { popUpTo(Screens.Login.route) { inclusive = true } }
                    },
            )

            Text(
                "ارسال مجدد",
                fontSize = 18.sp,
                fontWeight = FontWeight(600),
                color = Color(0xff333333),
                modifier = Modifier
                    .weight(0.4f)
                    .clickable {
                        if (second == 0 && minute == 0) {
                            minute = 1
                            second = 59
                            countDownState = true
                            viewModel.requestOtp(email)
                        }
                    },

                textAlign = TextAlign.Right
            )

        }
        if (showDialog) {
            // دیالوگ لودینگ برای نمایش در حین اعتبارسنجی کد
            Dialog(
                onDismissRequest = {},
                properties = DialogProperties(
                    dismissOnClickOutside = false,
                    dismissOnBackPress = false
                )
            ) {
                Card(
                    modifier = Modifier
                        .width(250.dp)
                        .height(60.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = "لطفا چند لحظه صبر کنید",
                            modifier = Modifier
                                .fillMaxWidth(.8f)
                                .padding(end = 10.dp),
                            textAlign = TextAlign.Right
                        )
                        val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
                        LottieAnimation(
                            composition,
                            modifier = Modifier.size(60.dp),
                            contentScale = ContentScale.Crop,
                            speed = 4.7f,
                            isPlaying = showDialog,
                            reverseOnRepeat = true,
                            restartOnPlay = true,
                            iterations = Int.MAX_VALUE
                        )
                    }
                }
            }
        }
    }
}
