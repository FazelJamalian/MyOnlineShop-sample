package com.fastjetservice.myonlineshop.ui.screens.common

// Remove these as selectedItem is no longer needed here
// import androidx.compose.runtime.mutableIntStateOf
// import androidx.compose.runtime.remember
// import androidx.compose.runtime.setValue
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.ui.navigation.Screens

data class BottomBarItem(
    val title: String,
    val icon: Int,
    val route: String
)

@Composable
fun AppBottomBar(navController: NavController) {
    val bottomBarItems = listOf(
        BottomBarItem(
            title = "پروفایل",
            icon = R.drawable.octagon,
            route = Screens.Profile.route // Add route
        ),
        BottomBarItem(
            title = "سبد خرید",
            icon = R.drawable.shopping,
            route = Screens.ShoppingCart.route // Add route
        ),
        BottomBarItem(
            title = "دسته بندی",
            icon = R.drawable.category,
            route = Screens.Categories.route // Add route
        ),
        BottomBarItem(
            title = "خانه",
            icon = R.drawable.home,
            route = Screens.Home.route // Add route
        ),
    )

    // Get current route from NavController
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    BottomAppBar(
        containerColor = Color.White
    ) {
        bottomBarItems.forEach { item -> // No need for index anymore
            NavigationBarItem(
                selected = currentRoute == item.route, // Determine selection based on current route
                label = {
                    Text(item.title)
                },
                icon = {
                    Image(
                        painter = painterResource(item.icon),
                        contentDescription = item.title,
                        modifier = Modifier.size(20.dp)
                    )
                },
                onClick = {
                    // Navigate to the item's route
                    // Prevent navigating to the same route again if already there
                    if (currentRoute != item.route) {
                        navController.navigate(item.route) {
                            // Pop up to the start destination of the graph to
                            // avoid building up a large stack of destinations
                            // on the back stack as users select items
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            // Avoid multiple copies of the same destination when
                            // reselecting the same item
                            launchSingleTop = true
                            // Restore state when reselecting a previously selected item
                            restoreState = true
                        }
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color(0xffFE593E).copy(.2f)
                )
            )
        }
    }
}
