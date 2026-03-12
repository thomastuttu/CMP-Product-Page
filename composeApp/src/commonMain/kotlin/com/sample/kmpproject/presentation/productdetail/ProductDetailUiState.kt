package com.sample.kmpproject.presentation.productdetail

import com.sample.kmpproject.domain.model.Product

data class ProductDetailUiState(
    val isLoading: Boolean = false,
    val product: Product? = null,
    val errorMessage: String? = null,
)
