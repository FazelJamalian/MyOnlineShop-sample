package com.fastjetservice.myonlineshop.ui.navigation

sealed class Screens(val route: String) {
    //AuthScreens
    object Splash : Screens("splash")
    object Login : Screens("login")
    object OTP : Screens("otp")
    object UserInfo : Screens("user-info")

    //Other
    object Categories : Screens("categories")
    object ChangePassword : Screens("change-password")
    object ChosenClothes : Screens("chosen-clothes")
    object FinalPayment : Screens("final-payment")
    object Home : Screens("home")
    object Information : Screens("information")
    object MensShirt : Screens("mens-shirt")
    object MyAddress : Screens("my-address")
    object BookMarks : Screens("book-marks")
    object ExperienceShopping : Screens("experience")
    object Notifications : Screens("notifications")
    object Orders : Screens("orders")
    object Product : Screens("product")
    object Profile : Screens("profile")
    object ShoppingCart : Screens("shopping-cart")


    fun routeWithArgs(vararg args: String): String =
        buildString {
            append(route)
            args.forEachIndexed { index, _ ->
                append("?$index={$index}")
            }
        }

    fun paramsWithArgs(vararg args: String): String =
        buildString {
            append(route)
            args.forEachIndexed { index, value ->
                append("?$index=$value")
            }
        }

}