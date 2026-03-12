package com.sample.kmpproject.presentation.productlist

import com.sample.kmpproject.domain.model.Product

data class ProductListUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val searchQuery: String = "",
    val errorMessage: String? = null,
)
