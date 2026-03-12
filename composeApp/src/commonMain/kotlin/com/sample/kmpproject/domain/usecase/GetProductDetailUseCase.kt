package com.sample.kmpproject.domain.usecase

import com.sample.kmpproject.domain.model.Product
import com.sample.kmpproject.domain.repository.ProductRepository

class GetProductDetailUseCase(
    private val repository: ProductRepository,
) {

    suspend operator fun invoke(id: Int): Result<Product> = repository.getProductDetail(id)
}
