package com.minishop.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiniShopTheme {
                val nav = rememberNavController()
                val s = remember { ShopState() }
                val go: (String) -> Unit = { r -> nav.navigate(r) { launchSingleTop = true } }
                NavHost(nav, startDestination = "login") {
                    composable("login") { LoginScreen(go) }
                    composable("register") { RegisterScreen(s, go) }
                    composable("home") { HomeScreen(s, go) }
                    composable("cart") { CartScreen(s, go) }
                    composable("checkout") { CheckoutScreen(s, go) }
                    composable("payment") { PaymentScreen(s, go) }
                    composable("profile") { ProfileScreen(s, go) }
                }
            }
        }
    }
}
