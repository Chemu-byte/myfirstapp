package com.lite.myfirstapp.screens.ProductListScreen

import com.lite.myfirstapp.R
import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter
import com.lite.myfirstapp.models.ProductModel
import com.lite.myfirstapp.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun ProductListScreen(navController: NavHostController) {
    val context = LocalContext.current
    val productViewModel = ProductViewModel(navController, context)
    val products = remember { mutableStateListOf<ProductModel>() }

    LaunchedEffect(Unit) {
        productViewModel.allProducts(products)
    }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Product List") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { }) {

                Icon(
                    Icons.Default.Add, contentDescription = "Add product"
                )
            }

        }
    ) { innerpadding ->
/*
        val products = listOf(
            ProductModel(
                id = "1",
                productname = "Shoes",
                productdescription = "heels",
                price = "5000",
                imageUri = R.drawable.heels.toString()
            ),
            ProductModel(
                id = "2",
                productname = "Dress",
                productdescription = "Coffee brown",
                price = "2800",
                imageUri = R.drawable.dress.toString()
            )

        )


         */
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerpadding)
                .padding(16.dp)
        ) {
            items(products) { item ->
                Card(
                    shape = RoundedCornerShape(size = 16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Gray),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),


                    ) {
                    Image(
                        painter = rememberAsyncImagePainter(item.imageUri),
                        contentDescription = item.productdescription,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxWidth().height(120.dp)
                    )
                    Spacer(modifier = Modifier.height((10.dp)))
                    Text(
                        text = item.productname,
                        color = Color.Black,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Price: ksh ${item.price}",
                        // text=item.productname
                        //color=Color.Black,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height((10.dp)))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Button(
                            onClick = {navController.navigate("UpdateProduct/${item.id}")},
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
                        ) {
                            Text(
                                text = "UPDATE",
                                fontWeight = FontWeight.Bold

                            )
                        }
                        Button(
                            onClick = { productViewModel.deleteProduct(item.id)},
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                        ) {
                            Text(
                                text = "DELETE",
                                fontWeight = FontWeight.Bold

                            )
                        }
                    }
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun ProductListPreview() {
    ProductListScreen(rememberNavController())
}

