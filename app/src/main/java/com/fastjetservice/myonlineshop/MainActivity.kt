package com.fastjetservice.myonlineshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.fastjetservice.myonlineshop.ui.navigation.MyNavGraph
import com.fastjetservice.myonlineshop.ui.theme.MyOnlineShopTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyOnlineShopTheme {
                MyNavGraph()
            }
        }
    }
}
