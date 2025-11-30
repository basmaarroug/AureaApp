package com.example.aureafashionapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.aureafashionapp.data.repositories.CartRepository
import com.example.aureafashionapp.navigation.AureaNavGraph
import com.example.aureafashionapp.screens.cart.CartViewModel
import com.example.aureafashionapp.screens.cart.CartViewModelFactory
import com.example.aureafashionapp.ui.theme.AureaFashionAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AureaFashionAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val cartRepository = CartRepository()
                    val navController = rememberNavController()
                    val cartViewModel: CartViewModel = viewModel(
                        factory = CartViewModelFactory(cartRepository)
                    )
                    AureaNavGraph(
                        navController = navController,
                        cartViewModel = cartViewModel
                    )
                }
            }
        }
    }
}