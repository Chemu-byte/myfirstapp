package com.lite.myfirstapp.screens.admin

import android.graphics.drawable.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.lite.myfirstapp.navigation.ROUTE_ADD_PRODUCT
import com.lite.myfirstapp.navigation.ROUTE_PRODUCTLIST


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Admin Dashboard") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Cyan,
                    titleContentColor = Color.Red
                ),
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Person, contentDescription = "Person")
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Exit")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.Cyan,
                contentColor = Color.White
            ) {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                    label = { Text("Settings") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") }
                )
            }
        },
        // floating action button
        floatingActionButton = {
            FloatingActionButton(onClick = {navController.navigate(ROUTE_ADD_PRODUCT)}) {
                Icon(Icons.Default.Add, contentDescription = "AddIcon")
            }
        }
    ) { innerpadding ->
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(innerpadding)
                .background(color=Color.White),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text="Welcome",
                fontSize=28.sp,
                color=Color.Black,
                fontFamily = FontFamily.Monospace,
            )
            DashboardCard(
                title="Add Products",
                background=Color.DarkGray,
                onClickable={navController.navigate(ROUTE_ADD_PRODUCT)}
            )
            Spacer(modifier=Modifier.height(16.dp))
            DashboardCard(
                title="View Products",
                background=Color.DarkGray,
                onClickable={navController.navigate(ROUTE_PRODUCTLIST)}
            )
        }
    }
}
@Composable
fun DashboardCard(title:String, background:Color,
                  onClickable:()->Unit) {
    Card(
        modifier= Modifier
            .height(150.dp)
            .width(150.dp)
            .padding(8.dp)
            .clickable { onClickable()},
        colors=CardDefaults.cardColors(
            containerColor=background),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        shape= RoundedCornerShape(16.dp)
    ){
        Box(modifier = Modifier
            .fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            Text(
                text=title,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color=Color.Cyan
            )
        }
    }
}
@Preview(showBackground=true)
@Composable
fun DashboardCardPreview() {
    DashboardCard(title="Hello", background=Color.DarkGray,onClickable={})
}
@Preview(showBackground=true)
@Composable
fun AdminPreview() {
    AdminScreen(rememberNavController())
}