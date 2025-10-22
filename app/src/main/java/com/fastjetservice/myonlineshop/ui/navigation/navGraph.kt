package com.fastjetservice.myonlineshop.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.fastjetservice.myonlineshop.ui.screens.auth.ConfirmCodeScreen
import com.fastjetservice.myonlineshop.ui.screens.auth.LoginScreen
import com.fastjetservice.myonlineshop.ui.screens.auth.SplashScreen
import com.fastjetservice.myonlineshop.ui.screens.auth.UserInfoScreen
import com.fastjetservice.myonlineshop.ui.screens.cart.FinalPaymentScreen
import com.fastjetservice.myonlineshop.ui.screens.cart.MyAddressScreen
import com.fastjetservice.myonlineshop.ui.screens.cart.ShoppingCartScreen
import com.fastjetservice.myonlineshop.ui.screens.home.HomeScreen
import com.fastjetservice.myonlineshop.ui.screens.products.CategoriesScreen
import com.fastjetservice.myonlineshop.ui.screens.products.ChosenClothes
import com.fastjetservice.myonlineshop.ui.screens.products.MensShirtScreen
import com.fastjetservice.myonlineshop.ui.screens.products.ProductScreen
import com.fastjetservice.myonlineshop.ui.screens.profile.ChangingPassScreen
import com.fastjetservice.myonlineshop.ui.screens.profile.InformationScreen
import com.fastjetservice.myonlineshop.ui.screens.profile.MYNotificationsScreen
import com.fastjetservice.myonlineshop.ui.screens.profile.MyBookMarksScreen
import com.fastjetservice.myonlineshop.ui.screens.profile.MyExperienceShoppingScreen
import com.fastjetservice.myonlineshop.ui.screens.profile.MyOrdersScreen
import com.fastjetservice.myonlineshop.ui.screens.profile.ProfileScreen


@Composable
fun MyNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screens.Splash.route
    ) {

        composable(route = Screens.Splash.route) {
            SplashScreen(navController = navController)
        }

        composable(
            route = Screens.Login.route
        ) {
            LoginScreen(navController = navController)

        }

        composable(route = Screens.Home.route) {
            HomeScreen(navController = navController)
        }

        composable(
            route = Screens.ChosenClothes.routeWithArgs("0:imgId"),
            arguments = listOf(
                navArgument("0") {
                    type = NavType.IntType
                }
            )
        ) {
            val selectedCategory = it.arguments?.getString("0")
            ChosenClothes(selectedCategory = selectedCategory.toString().toInt(), navController = navController)
        }

        composable(
            route = Screens.MensShirt.routeWithArgs("0:imgId"),
            arguments = listOf(
                navArgument("0") {
                    type = NavType.StringType
                }
            )
        ) {
            val imgId = it.arguments?.getString("0")
            MensShirtScreen(selectedCategory = imgId.toString().toInt(), navController = navController)
        }

        composable(
            route = Screens.OTP.routeWithArgs("0:email"),
            arguments = listOf(
                navArgument("0") {
                    type = NavType.StringType
                }
            )
        ) {
            val email = it.arguments?.getString("0")
            ConfirmCodeScreen(navController, email = email.toString())
        }
        composable(
            route = Screens.UserInfo.routeWithArgs("0:email"),
            arguments = listOf(
                navArgument("0") {
                    type = NavType.StringType
                }
            )
        ) {
            val email = it.arguments?.getString("0")
            UserInfoScreen(navController, email = email.toString())
        }
        composable(route = Screens.Product.routeWithArgs("0:productId"),
            arguments = listOf(
                navArgument("0") {
                    type = NavType.StringType
                }
            )
        ) {
            val productId = it.arguments?.getString("0")
            ProductScreen(navController, productId = productId.toString())
        }
        composable(route = Screens.Profile.route) {
            ProfileScreen(navController = navController)
        }
        composable(route = Screens.Orders.route) {
            MyOrdersScreen(navController = navController)
        }
        composable(Screens.BookMarks.route) {
            MyBookMarksScreen(navController)
        }

        composable(route = Screens.Categories.route) {
            CategoriesScreen(navController)
        }
        composable(route = Screens.Notifications.route) {
            MYNotificationsScreen(navController)
        }
        composable(route = Screens.MyAddress.route) {
            MyAddressScreen(navController)
        }
        composable(route = Screens.ExperienceShopping.route) {
            MyExperienceShoppingScreen(navController)
        }
        composable(route = Screens.ChangePassword.route) {
            ChangingPassScreen(navController)
        }
        composable(route = Screens.Information.route) {
            InformationScreen(navController)
        }
        composable(route = Screens.ShoppingCart.route) {
            ShoppingCartScreen(navController)
        }
        composable(route = Screens.FinalPayment.route) {
            FinalPaymentScreen(navController)
        }
    }
}