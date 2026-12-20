package com.lite.myfirstapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.lite.myfirstapp.screens.Add_Products.AddProductScreen
import com.lite.myfirstapp.screens.Add_Products.UpdateProductScreen
import com.lite.myfirstapp.screens.ProductListScreen.ProductListScreen
import com.lite.myfirstapp.screens.admin.AdminScreen
import com.lite.myfirstapp.screens.login.LoginScreen
import com.lite.myfirstapp.screens.onboardingscreen.OnboardingScreen
import com.lite.myfirstapp.screens.register.RegisterScreen
import com.lite.myfirstapp.screens.splashscreen.Splashscreen
import com.lite.myfirstapp.user.UserScreen

@Composable
fun AppNavHost(
    modifier:Modifier= Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination:String=ROUTE_SPLASH
) {
    NavHost(
        navController = navController,
        modifier=modifier,
        startDestination = startDestination
    ) {
     composable (ROUTE_SPLASH) { Splashscreen(navController)}
     composable(ROUTE_LOGIN)   { LoginScreen(navController)}
     composable(ROUTE_REGISTER) { RegisterScreen(navController)}
      composable(ROUTE_USER_DASHBOARD) {UserScreen(navController)}
        composable(ROUTE_ADMIN_DASHBOARD) { AdminScreen(navController) }
        composable (ROUTE_ADD_PRODUCT) { AddProductScreen(navController)}
        composable(ROUTE_PRODUCTLIST) {ProductListScreen(navController)}
        composable(
            ROUTE_UPDATE_PRODUCT,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: ""
            UpdateProductScreen(navController, id)
        }
        composable(ROUTE_ONBOARDING) { OnboardingScreen(navController) }
    }
    }
