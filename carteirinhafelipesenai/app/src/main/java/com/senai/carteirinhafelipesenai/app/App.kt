package com.senai.carteirinhafelipesenai.app

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.senai.carteirinhafelipesenai.app.navigation.AppNavHost
import com.senai.carteirinhafelipesenai.ui.theme.Carteirinhafelipesenai_theme

@Composable
fun App() {
    Carteirinhafelipesenai_theme() {
        val navController = rememberNavController()
        AppNavHost(
            navController = navController,
        )
    }
}