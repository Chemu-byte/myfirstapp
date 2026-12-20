package com.lite.myfirstapp.screens.Add_Products

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.google.firebase.database.FirebaseDatabase
import com.lite.myfirstapp.R
import com.lite.myfirstapp.models.ProductModel
import com.lite.myfirstapp.viewmodel.ProductViewModel

@Composable
fun UpdateProductScreen(navController: NavHostController, productId: String) {
    val context = LocalContext.current
    val productViewModel = ProductViewModel(navController, context)

    var productName by remember { mutableStateOf("") }
    var productPrice by remember { mutableStateOf("") }
    var productDescription by remember { mutableStateOf("") }
    var oldImageUrl by remember { mutableStateOf("") }
    var newImageUri by remember { mutableStateOf<Uri?>(null) }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? -> newImageUri = uri }

    // Load the product's current details once when the screen opens
    LaunchedEffect(productId) {
        FirebaseDatabase.getInstance().getReference("Products").child(productId).get()
            .addOnSuccessListener { snapshot ->
                val product = snapshot.getValue(ProductModel::class.java)
                if (product != null) {
                    productName = product.productname
                    productPrice = product.price
                    productDescription = product.productdescription
                    oldImageUrl = product.imageUri
                }
            }
            .addOnFailureListener {
                Toast.makeText(context, "Could not load product", Toast.LENGTH_SHORT).show()
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Update Product",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Picture: new one if picked, otherwise the old one
        Card(
            shape = CircleShape,
            modifier = Modifier
                .size(150.dp)
                .clickable { imagePickerLauncher.launch("image/*") }
        ) {
            AsyncImage(
                model = newImageUri ?: oldImageUrl.ifEmpty { R.drawable.webb },
                contentDescription = "Product image",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }

        TextButton(onClick = { imagePickerLauncher.launch("image/*") }) {
            Text("Change image")
        }

        OutlinedTextField(
            value = productName,
            onValueChange = { productName = it },
            label = { Text("Product name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = productPrice,
            onValueChange = { productPrice = it },
            label = { Text("Price") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = productDescription,
            onValueChange = { productDescription = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                productViewModel.updateProduct(
                    productId = productId,
                    name = productName,
                    price = productPrice,
                    description = productDescription,
                    imageUri = newImageUri
                )
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Green),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("UPDATE PRODUCT", fontWeight = FontWeight.Bold)
        }

        TextButton(onClick = { navController.popBackStack() }) {
            Text("Cancel")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UpdateProductPreview() {
    UpdateProductScreen(rememberNavController(), "1")
}