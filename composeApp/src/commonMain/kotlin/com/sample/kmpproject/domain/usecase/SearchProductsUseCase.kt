package com.sample.kmpproject.domain.usecase

import com.sample.kmpproject.domain.model.Product
import com.sample.kmpproject.domain.repository.ProductRepository

class SearchProductsUseCase(
    private val repository: ProductRepository,
) {

    suspend operator fun invoke(query: String): Result<List<Product>> =
        repository.searchProducts(query)
}
