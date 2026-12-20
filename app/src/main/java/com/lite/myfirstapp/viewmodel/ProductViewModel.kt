package com.lite.myfirstapp.viewmodel

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.lite.myfirstapp.Network.CloudinaryAPI
import com.lite.myfirstapp.models.ProductModel
import com.lite.myfirstapp.navigation.ROUTE_PRODUCTLIST
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.jvm.java

class ProductViewModel (
    val navController: NavHostController,
    var context: Context
) {
    val uploadPresent = "Products"
    val cloudinaryUrl =
        "https://api.cloudinary.com/v1_1/szdtumwl/upload" //replace dojp0mlml with your cloud name
    val uploadPreset = "iwe6d473"
    val databasereference = FirebaseDatabase.getInstance().getReference("Products")

    //add AddProduct function
    fun addProduct(name: String, price: String, description: String, imageUri: Uri?) {
        val ref = databasereference.push()
        val currentUser = FirebaseAuth.getInstance().currentUser
        val userId = currentUser?.uid ?: ""
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val imageUrl = if (imageUri != null) {
                    uploadToCloudinary(context = context, uri = imageUri)
                } else {
                    ""
                }
                // product data to be stored in realtime db
                val productData = mapOf(
                    "id" to ref.key,
                    "productname" to name,
                    "price" to price,
                    "productdescription" to description,
                    "userId" to userId,
                    "imageUri" to imageUrl
                )
                ref.setValue(productData).addOnCompleteListener {
                    if (it.isSuccessful) {
                        Toast.makeText(context, "product added successfully", Toast.LENGTH_LONG)
                            .show()
                        //navigate to productlist
                        navController.navigate(ROUTE_PRODUCTLIST)

                    } else {
                        Toast.makeText(
                            context,
                            "Error: ${it.exception?.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            } catch (e: Exception) {
                CoroutineScope(Dispatchers.Main).launch {
                    Toast.makeText(context, "Upload failed ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }

    }
//upload  image to cloudinary function

    private suspend fun uploadToCloudinary(context: Context, uri: Uri): String {
        // Get the selected image
        val inputStream =
            context.contentResolver.openInputStream(uri) ?: throw Exception("Image read failed")
        // Convert image to bytes
        val fileBytes = inputStream.readBytes()
        // Create image request body
        val requestBody = fileBytes.toRequestBody("image/*".toMediaType())
        // Create multipart file
        val filePart = MultipartBody.Part.createFormData("file", "image.jpg", requestBody)
        // Create upload preset
        val preset = uploadPreset.toRequestBody("text/plain".toMediaType())
        // Create Retrofit
        val retrofit = Retrofit
            .Builder()
            .baseUrl("https://api.cloudinary.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        // Create Cloudinary API
        val cloudinaryAPI = retrofit.create(
            CloudinaryAPI::class.java
        )
        // Make the Cloudinary API call
        val response = cloudinaryAPI.uploadImage(filePart, preset)
        // Check response
        if (response.isSuccessful) {
            // Get Cloudinary image URL
            return response.body()?.secure_url
                ?: throw Exception("Image URL not found")
        } else {
            throw Exception(
                "Cloudinary upload failed: ${response.message()}"
            )
        }
    }

    //Fetch products
    fun allProducts(products: SnapshotStateList<ProductModel>) {
        databasereference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                products.clear()
                for (snap in snapshot.children) {
                    val retrivedProduct = snap.getValue(ProductModel::class.java)
                    if (retrivedProduct != null) {
                        products.add(retrivedProduct)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, error.message, Toast.LENGTH_SHORT).show()
            }
        })
    }
    //Update Products
    fun updateProduct(
        productId: String, name: String, price: String,
        description: String, imageUri: Uri?
    ) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val newImageUrl = imageUri?.let { uploadToCloudinary(context, it) }
                val currentUser = FirebaseAuth.getInstance().currentUser
                val userId = currentUser?.uid ?: ""
                val updates = mutableMapOf<String, Any>(
                    "id" to productId,
                    "productname" to name,
                    "price" to price,
                    "productdescription" to description,
                    "userId" to userId
                )
                if (!newImageUrl.isNullOrEmpty()) {
                    updates["imageUrl"] = newImageUrl
                }

                databasereference.child(productId).updateChildren(updates)
                    .addOnSuccessListener {
                        Toast.makeText(context, "Product updated successfully", Toast.LENGTH_SHORT).show()
                        navController.navigate(ROUTE_PRODUCTLIST)
                    }
                    .addOnFailureListener {
                        Toast.makeText(context, "Failed to update product", Toast.LENGTH_SHORT).show()
                    }

            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Update failed: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    //Delete Products
    fun deleteProduct(productId: String) {
        databasereference.child(productId).removeValue()
            .addOnSuccessListener {
                Toast.makeText(context, "Product deleted successfully", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(context, "Failed to delete product", Toast.LENGTH_SHORT).show()
            }
    }
}

