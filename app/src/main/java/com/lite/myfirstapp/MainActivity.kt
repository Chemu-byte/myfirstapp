package com.lite.myfirstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import com.lite.myfirstapp.navigation.AppNavHost
import com.lite.myfirstapp.screens.Add_Products.AddProductScreen
import com.lite.myfirstapp.screens.Add_Products.UpdateProductScreen
import com.lite.myfirstapp.screens.ProductListScreen.ProductListScreen
import com.lite.myfirstapp.screens.login.LoginScreen
import com.lite.myfirstapp.screens.onboardingscreen.OnboardingScreen
import com.lite.myfirstapp.screens.register.RegisterScreen
import com.lite.myfirstapp.screens.splashscreen.Splashscreen
import com.lite.myfirstapp.ui.theme.MyfirstappTheme
import com.lite.myfirstapp.user.UserScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavHost()
            //Splashscreen()
            //LoginScreen()
            //RegisterScreen()
           // AddProductScreen(rememberNavController())
            //ProductListScreen(rememberNavController())
           // UpdateProductScreen(rememberNavController(),"1")
            //OnboardingScreen(rememberNavController())
            //UserScreen(rememberNavController())

        }
    }
}
@Composable
fun MyScreen(){
    Column(
        modifier= Modifier
            .fillMaxSize()
            .background(color=Color.White),
        horizontalAlignment=Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ) {
        Text(
            text = "hello good evening!",
            color = Color.Green,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Cursive
        )
        Text(
            text = "jetpack compose",
            fontSize = 24.sp,
            color = Color.Magenta,
            fontFamily = FontFamily.SansSerif

        )
    }
}
@Preview(showBackground = true)
@Composable
fun MyScreenPreview() {
    MyScreen()
}