package com.sample.kmpproject.presentation.productdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.sample.kmpproject.presentation.di.AppModule

@Composable
fun ProductDetailScreen(
    productId: Int,
    modifier: Modifier = Modifier,
    viewModel: ProductDetailViewModel = viewModel(
        key = productId.toString(),
    ) { AppModule.productDetailViewModel(productId) },
) {
    val uiState by viewModel.uiState.collectAsState()

    when {
        uiState.isLoading && uiState.product == null -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator()
            }
        }
        uiState.errorMessage != null && uiState.product == null -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = uiState.errorMessage ?: "Unknown error",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error,
                )
            }
        }
        uiState.product != null -> {
            val product = uiState.product!!
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                AsyncImage(
                    model = product.thumbnailUrl ?: product.imageUrls.firstOrNull(),
                    contentDescription = product.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    contentScale = ContentScale.Fit,
                )
                Text(
                    text = product.title,
                    style = MaterialTheme.typography.headlineMedium,
                )
                if (product.brand.isNotEmpty()) {
                    Text(
                        text = "Brand: ${product.brand}",
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
                Text(
                    text = "$${product.price}",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
                if (product.rating > 0) {
                    Text(
                        text = "Rating: ${product.rating}",
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
                if (product.description.isNotEmpty()) {
                    Text(
                        text = product.description,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }
    }
}
