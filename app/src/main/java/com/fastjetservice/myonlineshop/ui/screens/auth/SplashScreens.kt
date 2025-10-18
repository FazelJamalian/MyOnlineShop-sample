package com.fastjetservice.myonlineshop.ui.screens.auth

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.ui.navigation.Screens
import kotlinx.coroutines.delay


@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() { // Create a new Preview function
    val previewNavController = rememberNavController()
    // For preview, we can't easily provide a Hilt ViewModel.
    // Consider creating a version of SplashScreen that accepts a loggedIn status directly
    // or use a fake ViewModel if complex logic needs to be previewed.
    // For now, this preview might not reflect the dynamic navigation logic.
    SplashScreen(
        navController = previewNavController,
        authViewModel = hiltViewModel()
    ) // This will likely fail in preview if AuthViewModel has non-previewable dependencies
}

@Composable
fun SplashScreen(navController: NavController, authViewModel: AuthViewModel = hiltViewModel()) {
    val isLoggedIn = authViewModel.isLoggedIn.collectAsState(initial = false).value


    Box(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xffFCF3EC)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = "logo online shop",
                modifier = Modifier
                    .width(159.dp)
                    .height(132.dp)
            )
            Spacer(Modifier.height(20.dp))
            Image(
                painter = painterResource(R.drawable.online),
                contentDescription = "logo online shop",
                modifier = Modifier
                    .width(198.dp)
                    .height(38.dp)
            )
        }
        Canvas(
            Modifier.fillMaxSize()
        ) {
            drawCircle(
                color = Color(0xffFCEDDF),
                center = Offset(x = 980f, y = 50f),
                radius = 392f
            )
            drawCircle(
                color = Color(0xffFCEDDF),
                center = Offset(x = 5f, y = 900f),
                radius = 130f
            )
            drawCircle(
                color = Color(0xffFCEDDF),
                center = Offset(x = 70f, y = 2150f),
                radius = 392f
            )
        }

        LaunchedEffect(Unit) {
            delay(4000)
            if (isLoggedIn) {
                navController.navigate(Screens.Home.route) {
                    popUpTo(navController.graph.startDestinationId) { // Pop up to the start destination of the graph
                        inclusive = true
                    }
                    // Ensure Home is single top or clear back stack appropriately
                    launchSingleTop = true
                }
            } else {
                navController.navigate(Screens.Login.route) {
                    popUpTo(navController.graph.startDestinationId) { // Pop up to the start destination of the graph
                        inclusive = true
                    }
                    // Ensure Login is single top or clear back stack appropriately
                    launchSingleTop = true
                }
            }
        }
    }
}
