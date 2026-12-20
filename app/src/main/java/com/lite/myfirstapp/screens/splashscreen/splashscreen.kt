package com.lite.myfirstapp.screens.splashscreen


import androidx.compose.foundation.Image
import com.lite.myfirstapp.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.lite.myfirstapp.navigation.ROUTE_REGISTER
import kotlinx.coroutines.delay

@Composable
fun Splashscreen( navController: NavHostController){
    LaunchedEffect(true) {
        delay(2000)
        navController.navigate(ROUTE_REGISTER)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color =Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
      Text(
          text="Good Evening",
          color = Color.Red,
          fontSize = 28.sp,
          fontFamily = FontFamily.Cursive,
          fontWeight = FontWeight.Bold

      )
        Image(
            painter = painterResource(id=R.drawable.tech),
            contentDescription = "logo",
            modifier = Modifier.size(250.dp)
                .clip(CircleShape)


        )
    }

}
@Preview(showBackground = true)
@Composable
fun SplashscreenPreview() {
    Splashscreen(rememberNavController())
}