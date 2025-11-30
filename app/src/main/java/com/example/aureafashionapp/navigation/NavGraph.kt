package com.example.aureafashionapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.aureafashionapp.screens.SplashScreen
import com.example.aureafashionapp.screens.OnboardingScreen
import com.example.aureafashionapp.screens.auth.LoginScreen
import com.example.aureafashionapp.screens.auth.RegisterScreen
import com.example.aureafashionapp.screens.home.HomeScreen
import com.example.aureafashionapp.screens.product.ProductDetailScreen
import com.example.aureafashionapp.screens.cart.CartScreen
import com.example.aureafashionapp.screens.cart.CartViewModel
import com.example.aureafashionapp.screens.OrderConfirmationScreen
import com.example.aureafashionapp.screens.ProfileScreen

@Composable
fun AureaNavGraph(
    navController: NavHostController,
    cartViewModel: CartViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(navController)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }
        composable(Screen.Login.route) {
            LoginScreen(navController)
        }

        composable(Screen.Home.route) {
            HomeScreen(navController, cartViewModel)
        }
        composable(
            route = "product_detail/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId")
            ProductDetailScreen(
                navController = navController,
                productId = productId,
                cartViewModel = cartViewModel
            )
        }
        composable(Screen.Cart.route) {
            CartScreen(navController, cartViewModel)
        }
        composable(Screen.OrderConfirmation.route) {
            OrderConfirmationScreen(navController)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController)
        }
    }
}