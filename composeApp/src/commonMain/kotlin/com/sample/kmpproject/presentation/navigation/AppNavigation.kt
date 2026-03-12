package com.sample.kmpproject.presentation.navigation

import com.sample.kmpproject.domain.model.Product

sealed class Screen {

    data object ProductList : Screen()

    data class ProductDetail(val productId: Int) : Screen()
}
