package com.sample.kmpproject.domain.usecase

import com.sample.kmpproject.domain.model.Product
import com.sample.kmpproject.domain.repository.ProductRepository

class GetProductsUseCase(
    private val repository: ProductRepository,
) {

    suspend operator fun invoke(): Result<List<Product>> = repository.getProducts()
}
