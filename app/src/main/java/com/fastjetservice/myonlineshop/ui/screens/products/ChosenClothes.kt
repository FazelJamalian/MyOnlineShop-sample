package com.fastjetservice.myonlineshop.ui.screens.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.fastjetservice.myonlineshop.R
import com.fastjetservice.myonlineshop.domain.model.Categories
import com.fastjetservice.myonlineshop.ui.navigation.Screens
import com.fastjetservice.myonlineshop.ui.screens.common.AnimatedNavDrawer
import com.fastjetservice.myonlineshop.ui.screens.common.AppBottomBar
import com.fastjetservice.myonlineshop.ui.screens.common.AppTopBar
import com.fastjetservice.myonlineshop.ui.screens.common.MostPopular
import com.fastjetservice.myonlineshop.util.Constants

@Composable
fun ChosenClothes(
    selectedCategory: Int?,
    viewModel: ProductViewModel = hiltViewModel(),
    navController: NavController
) {
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    var searchTextField by remember {
        mutableStateOf("")
    }


    val categoriesItems by viewModel.categories.collectAsState()

    /*listOf(
    Categories(
        title = "زنانه", icon = R.drawable.dress
    ), Categories(
        title = "مردانه", icon = R.drawable.shirt
    ), Categories(
        title = "پسرانه", icon = R.drawable.tshirt
    ), Categories(
        title = "دخترانه", icon = R.drawable.wemonshirt
    ), Categories(
        title = "کفش", icon = R.drawable.shoes
    ), Categories(
        title = "بچگانه", icon = R.drawable.kido
    )
)*/
    val categoriesItems1 = listOf(
        Categories(
            title = "بلوز و پیراهن", icon = R.drawable.rectangle1
        ), Categories(
            title = "تیشرت و پولیور", icon = R.drawable.rectangle2
        ), Categories(
            title = "راحتی", icon = R.drawable.rectangle3
        ), Categories(
            title = "شلوار و شلوارک", icon = R.drawable.rectangle4
        ), Categories(
            title = "جوراب", icon = R.drawable.rectangle6
        ), Categories(
            title = "کیف", icon = R.drawable.rectangle5
        )
    )

    val productsPopular by viewModel.products.collectAsState()

    Scaffold(
        topBar = { AppTopBar(scope, drawerState) },
        bottomBar = { AppBottomBar(navController) }) { innerPadding ->

        Box(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color(0xffFCF3EC))
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    categoriesItems.forEach { item ->
                        val imageUrl = Constants.BASE_URL + item.image

                        val borderColor =
                            if (item.id == selectedCategory) Color(0xffEF472C) else Color.Transparent
                        val size = if (item.id == selectedCategory) 62 else 52
                        val imgSize = if (item.id == selectedCategory) 42 else 35
                        val imgColor2 =
                            if (item.id == selectedCategory) Color.Black else Color.LightGray
                        val imgColor1 =
                            if (item.id == selectedCategory) Color.White else Color.DarkGray
                        Card(
                            modifier = Modifier
                                .padding(vertical = 10.dp)
                                .size(size.dp)
                                .border(
                                    width = 1.dp,
                                    color = borderColor,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .background(color = Color.White, shape = RoundedCornerShape(14.dp))
                                .padding(8.dp), colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ), shape = RoundedCornerShape(14.dp)
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                AsyncImage(
                                    model = imageUrl,
                                    contentDescription = item.name,
                                    modifier = Modifier
                                        .size(imgSize.dp)
                                        .padding(3.dp),
                                    colorFilter = ColorFilter.lighting(
                                        multiply = imgColor1, add = imgColor2
                                    )
                                )
                            }
                        }
                    }
                }
                Text(
                    "پوشاک مردانه",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 23.dp),
                    fontSize = 18.sp,
                    fontWeight = FontWeight(800),
                    color = Color.Black,
                    textAlign = TextAlign.Right
                )
                TextField(
                    value = searchTextField,
                    onValueChange = {
                        searchTextField = it
                    },
                    trailingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.searchnormal),
                            contentDescription = "search",
                            tint = Color(0XffFE593E),
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    placeholder = {
                        Text(
                            text = "هرچی میخوای جستوجو کن...",
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Right,
                            style = TextStyle(textDirection = TextDirection.Rtl),
                            color = Color(0xffA1A0A0),
                            fontSize = 15.sp
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .padding(start = 25.dp, end = 20.dp, top = 8.dp),
                    textStyle = TextStyle(
                        textAlign = TextAlign.Right, textDirection = TextDirection.Rtl
                    ),
                    shape = RoundedCornerShape(18.dp)
                )
                LazyHorizontalGrid(
                    rows = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(215.dp)
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    reverseLayout = true
                ) {
                    items(categoriesItems1) { item ->
                        Card(
                            modifier = Modifier
                                .width(110.dp)
                                .height(30.dp)
                                .padding(start = 10.dp, top = 20.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            onClick = {
                                navController.navigate(Screens.MensShirt.paramsWithArgs(item.icon.toString()))
                            }) {
                            Column(
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Image(
                                    painter = painterResource(item.icon),
                                    contentDescription = item.title,
                                    modifier = Modifier
                                        .size(50.dp)
                                        .padding(4.dp),
                                )
                                Text(
                                    text = item.title, modifier = Modifier.padding(top = 6.dp)
                                )
                            }
                        }
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 24.dp, end = 24.dp, top = 20.dp)
                ) {
                    IconButton(
                        onClick = {}, modifier = Modifier
                            .weight(0.1f)
                            .size(27.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = "arrow back",
                            modifier = Modifier.size(20.dp),
                            tint = Color(0xffE02508)
                        )
                    }
                    Text(
                        text = "مشاهده همه",
                        fontWeight = FontWeight(500),
                        modifier = Modifier.weight(0.3f)
                    )
                    Text(
                        text = "پرفروش ترین های هفته گذشته",
                        fontWeight = FontWeight(800),
                        modifier = Modifier.weight(0.6f),
                        textAlign = TextAlign.Right,
                        fontSize = 16.sp
                    )
                }
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 10.dp), reverseLayout = true
                ) {
                    items(productsPopular) { item ->
                        val imageUrl = Constants.BASE_URL + item.image
                        MostPopular(
                            productId = item.id.toString(),
                            imageUrl = imageUrl,
                            title = item.name,
                            price = item.price,
                            discount = item.discount ?: "",
                            navController = navController,
                        )
                    }
                }

            }
            AnimatedNavDrawer(drawerState, navController)

        }

    }
}



