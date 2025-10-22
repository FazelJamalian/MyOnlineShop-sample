package com.fastjetservice.myonlineshop.ui.screens.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.fastjetservice.myonlineshop.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(scope: CoroutineScope, drawerState: DrawerState) {
    var navIcon by remember {
        mutableStateOf(Icons.Outlined.Menu)
    }
    navIcon = if (drawerState.isClosed) {
        Icons.Default.Menu
    } else {
        Icons.Default.Close
    }
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = "logo",
                    modifier = Modifier
                        .width(56.dp)
                        .height(37.dp)
                )
                Image(
                    painter = painterResource(R.drawable.online),
                    contentDescription = "logo",
                    modifier = Modifier
                        .width(75.dp)
                        .height(30.dp)
                )
            }
        },
        navigationIcon = {
            IconButton(
                onClick = {

                }
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBackIosNew,
                    contentDescription = "back",
                    modifier = Modifier.size(24.dp)
                )
            }
        },
        actions = {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.fazel_jamalian),
                    contentDescription = "prof image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(50))
                )
                Spacer(Modifier.width(5.dp))
                IconButton(
                    onClick = {},
                    modifier = Modifier.size(24.dp)
                ) {
                    BadgedBox(
                        badge = {
                            Badge(containerColor = Color.Red, contentColor = Color.White)
                        },
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Notifications,
                            contentDescription = "notification",
                        )
                    }
                }
                Spacer(Modifier.width(5.dp))
                IconButton(
                    onClick = {
                        if (drawerState.isClosed) {
                            scope.launch {
                                drawerState.open()
                            }
                            navIcon = Icons.Default.Close
                        } else {
                            scope.launch {
                                drawerState.close()
                            }
                            navIcon = Icons.Default.Menu
                        }
                    }
                ) {
                    Icon(
                        imageVector = navIcon,
                        contentDescription = "Menu",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    )

}
