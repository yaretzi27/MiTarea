package com.cyls.mitarea.data

sealed class AppScreens(val route: String){
    object PrimeraPantalla : AppScreens("Home")
    object SegundaPantalla : AppScreens("Detalle")
}