package com.sample.kmpproject.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.sample.kmpproject.presentation.navigation.Screen
import com.sample.kmpproject.presentation.productdetail.ProductDetailScreen
import com.sample.kmpproject.presentation.productlist.ProductListScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    MaterialTheme {
        var currentScreen by remember { mutableStateOf<Screen>(Screen.ProductList) }

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                when (val screen = currentScreen) {
                    is Screen.ProductList -> {
                        TopAppBar(title = { Text("Products") })
                    }
                    is Screen.ProductDetail -> {
                        TopAppBar(
                            title = { Text("Product Detail") },
                            navigationIcon = {
                                TextButton(onClick = { currentScreen = Screen.ProductList }) {
                                    Text("Back")
                                }
                            },
                        )
                    }
                }
            },
        ) { paddingValues ->
            when (val screen = currentScreen) {
                is Screen.ProductList -> {
                    ProductListScreen(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        onProductClick = { product ->
                            currentScreen = Screen.ProductDetail(product.id)
                        },
                    )
                }
                is Screen.ProductDetail -> {
                    ProductDetailScreen(
                        productId = screen.productId,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                    )
                }
            }
        }
    }
}
