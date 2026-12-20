package com.lite.myfirstapp.models


import com.lite.myfirstapp.R

data class OnboardingItem(
    val title: String,
    val description: String,
    val imageRes: Int
)

val onboardingItems = listOf(
    OnboardingItem("Welcome to My Shop", "Discover amazing products", R.drawable.tech),
    OnboardingItem("Browse Products", "Find thousands of products in one place", R.drawable.webb),
    OnboardingItem("Fast and Secure Delivery", "Enjoy fast, safe delivery to your door", R.drawable.tech)
)