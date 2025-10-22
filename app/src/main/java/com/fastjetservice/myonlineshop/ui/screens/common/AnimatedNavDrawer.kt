package com.fastjetservice.myonlineshop.ui.screens.common

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerState
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.ui.navigation.Screens

data class NavDrawerItem(
    val title: String,
    val icon: Int
)

@Composable
fun AnimatedNavDrawer(drawerState: DrawerState, navController: NavController) {
    val navDrawerItems = listOf(
        NavDrawerItem(
            title = "پروفایل",
            icon = R.drawable.userprofile

        ),
        NavDrawerItem(
            title = "سفارشات من",
            icon = R.drawable.bougth
        ),
        NavDrawerItem(
            title = "پشتیبانی",
            icon = R.drawable.supporting

        ),
        NavDrawerItem(
            title = "قوانین و مقررات",
            icon = R.drawable.rules

        ),
        NavDrawerItem(
            title = "درباره ما",
            icon = R.drawable.people

        ),
        NavDrawerItem(
            title = "ارتباط با ما",
            icon = R.drawable.contactus

        ),
    )
    var selectedNavItem by remember {
        mutableIntStateOf(-1)
    }
    AnimatedVisibility(
        visible = drawerState.isOpen,
        enter = slideInVertically(animationSpec = tween(1000)) + fadeIn(
            animationSpec = tween(
                1000
            )
        ),
        exit = slideOutVertically(animationSpec = tween(1000)) + fadeOut(
            animationSpec = tween(
                1000
            )
        ),
    ) {
        Box(
            modifier = Modifier
                .padding(start = 7.dp, end = 7.dp, top = 10.dp)
                .fillMaxWidth()
                .fillMaxHeight(0.7f)
                .background(Color.White, RoundedCornerShape(8.dp))
                .border(
                    width = 1.dp,
                    color = Color(0xFFFC5234),
                    shape = RoundedCornerShape(8.dp)
                )
                .clip(RoundedCornerShape(8.dp))
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp)
            ) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xffFCEDDF)
                        ),
                        onClick = {
                            navController.navigate(Screens.Information.route)
                        }
                    ) {
                        Row(
                            Modifier
                                .fillMaxSize()
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "09212054742",
                                modifier = Modifier.weight(.5f),
                                color = Color(0xff6F6D6D)
                            )
                            Text(
                                text = "سید محمد فاضل جمالیان",
                                textAlign = TextAlign.Right,
                                modifier = Modifier
                                    .weight(.3f)
                                    .padding(end = 8.dp)
                            )
                            Image(
                                painter = painterResource(R.drawable.fazel_jamalian),
                                contentDescription = "",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(37.dp)
                                    .clip(CircleShape)
                            )
                        }
                    }
                }
                item {
                    navDrawerItems.forEachIndexed { index, item ->
                        NavigationDrawerItem(
                            modifier = Modifier.padding(top = 5.dp),
                            selected = selectedNavItem == index,
                            onClick = {
                                selectedNavItem = index
                                when (item.title) {
                                    "پروفایل" -> {
                                        navController.navigate(Screens.Profile.route)
                                    }

                                    "سفارشات من" -> {
                                        navController.navigate(Screens.Orders.route)
                                    }

                                    "پشتیبانی" -> Unit

                                    "قوانین و مقررات" -> Unit

                                    "درباره ما" -> Unit

                                    "ارتباط با ما" -> Unit

                                }
                            },
                            label = {
                                Image(
                                    painter = painterResource(item.icon),
                                    contentDescription = item.title,
                                    modifier = Modifier.size(22.dp)
                                )
                            },
                            icon = {
                                Text(
                                    text = item.title,
                                    modifier = Modifier.fillMaxWidth(.9f),
                                    textAlign = TextAlign.Right
                                )
                            },
                            shape = RoundedCornerShape(8.dp),
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = Color(0xffFCEDDF),
                                unselectedContainerColor = Color.White
                            )
                        )
                    }
                }
            }
        }
    }
}
