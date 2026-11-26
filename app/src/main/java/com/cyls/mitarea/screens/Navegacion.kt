package com.cyls.mitarea.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cyls.mitarea.data.AppScreens

@Composable
fun Navegacion(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.PrimeraPantalla.route){
        composable(route = AppScreens.PrimeraPantalla.route) {
            PrimeraPantalla(navController)
        }
        composable(route = AppScreens.SegundaPantalla.route){
            SegundaPantalla(navController)
        }
    }
}