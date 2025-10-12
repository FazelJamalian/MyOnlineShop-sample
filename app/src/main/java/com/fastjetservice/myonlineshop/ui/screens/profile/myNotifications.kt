package com.fastjetservice.myonlineshop.ui.screens.profile

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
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
fun MYNotificationsScreenPreview() { // Create a new Preview function
    val previewNavController = rememberNavController()
    MYNotificationsScreen(navController = previewNavController)
}

@Composable
fun MYNotificationsScreen(navController: NavController) {
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val notification = listOf(
        NotificationModal(
            title = "بازگشت وجه",
            message = "متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد. متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد"
        ),
        NotificationModal(
            title = "بازگشت وجه",
            message = "متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد. متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد"
        ),
        NotificationModal(
            title = "بازگشت وجه",
            message = "متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد. متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد"
        ),
        NotificationModal(
            title = "بازگشت وجه",
            message = "متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد. متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد"
        ),
        NotificationModal(
            title = "بازگشت وجه",
            message = "متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد. متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد"
        ),
        NotificationModal(
            title = "بازگشت وجه",
            message = "متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد. متن اعلان در اینجا نوشته می شود. ممکن است این اعلان لینک داشته باشد"
        )
    )
    Scaffold(
        topBar = { AppTopBar(scope, drawerState) },
        bottomBar = { AppBottomBar(navController) }
    ) { innerPadding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(color = Color(0xffFCF3EC))
        ) {
            Column(
                Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .shadow(
                            20.dp,
                            shape = RoundedCornerShape(bottomEnd = 24.dp, bottomStart = 20.dp),
                        )
                        .background(
                            brush = Brush.linearGradient(
                                listOf(
                                    Color(0xffE32A0D), Color(0xffFD937F)
                                )
                            ), shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                        )
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.End,
                    ) {
                        Text(
                            text = "شایان عظیمی طبس",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = "09384742335",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                    Image(
                        painter = painterResource(R.drawable.profile1),
                        contentDescription = "",
                        modifier = Modifier.size(100.dp)
                    )
                }
                Spacer(Modifier.height(25.dp))
                Text(
                    textAlign = TextAlign.End,
                    text = "اعلانات من",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(15.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StatusNotification("خوانده شده")
                    Spacer(Modifier.width(25.dp))
                    StatusNotification("خوانده نشده")
                }
                Spacer(Modifier.height(15.dp))
                LazyColumn(
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(notification) { item ->
                        MyNotifications(
                            title = item.title,
                            message = item.message
                        )
                        Spacer(Modifier.height(10.dp))
                    }
                }
            }
            AnimatedNavDrawer(drawerState, navController)
        }
    }
}

data class NotificationModal(
    val title: String,
    val message: String
)

@Composable
fun StatusNotification(title: String) {
    Row(
        horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title, fontSize = 16.sp, fontWeight = FontWeight.Bold
        )
        Box(
            Modifier
                .background(
                    color = if (title == "خوانده شده") Color(0xFFFAC5A7) else Color(0xffEF472C),
                    shape = RoundedCornerShape(5.dp)
                )
                .size(20.dp)
        )
    }
}

@Composable
fun MyNotifications(title: String, message: String) {
    var stateExpanded by remember {
        mutableStateOf(false)
    }
    val rotate by animateFloatAsState(
        targetValue = if (stateExpanded) 180f else 0f,
        animationSpec = tween(1200),
    )
    var borderColor by remember {
        mutableStateOf(Color(0xffEF472C))
    }
    if (stateExpanded) borderColor = Color.Transparent
    Box(
        Modifier
            .width(320.dp)
            .background(Color.White, shape = RoundedCornerShape(18.dp))
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Column(Modifier.weight(5f)) {
                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 5.dp),
                        text = title,
                        textAlign = TextAlign.End
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 5.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "1402/7/26",
                            fontSize = 14.sp,
                            color = Color(0xff6F6D6D)
                        )
                        Text(
                            "غرفه دار", fontSize = 14.sp, color = Color(0xff6F6D6D)
                        )
                    }
                }
                Image(
                    painter = painterResource(R.drawable.messagenotification),
                    contentDescription = "",
                    modifier = Modifier
                        .weight(1f)
                        .size(45.dp)
                )
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 15.dp, vertical = 10.dp)
                    .animateContentSize(tween(1200))
                    .border(1.dp, color = borderColor, shape = RoundedCornerShape(14.dp))
                    .background(color = Color(0xffFCF3EC), shape = RoundedCornerShape(14.dp)),
                //shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xffFCF3EC)),
                onClick = { stateExpanded = !stateExpanded },
                elevation = CardDefaults.elevatedCardElevation(0.dp)
            ) {
                Column(Modifier.fillMaxSize()) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowDown,
                            contentDescription = "",
                            modifier = Modifier
                                .size(16.dp)
                                .rotate(rotate)
                        )
                        Text(
                            text = "مشاهده اعلان",
                            fontSize = 16.sp
                        )
                    }
                    if (stateExpanded) {
                        HorizontalDivider(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            color = Color.LightGray,
                            thickness = 1.dp
                        )
                        Text(
                            text = message,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            textAlign = TextAlign.Right,
                            style = TextStyle(textDirection = TextDirection.Rtl),
                            fontSize = 15.sp,
                            lineHeight = TextUnit.Unspecified
                        )
                    }
                }
            }
        }

    }
}