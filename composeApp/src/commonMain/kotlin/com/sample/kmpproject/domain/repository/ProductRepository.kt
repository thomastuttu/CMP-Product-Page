package com.sample.kmpproject.domain.repository

import com.sample.kmpproject.domain.model.Product

interface ProductRepository {

    suspend fun getProducts(): Result<List<Product>>

    suspend fun searchProducts(query: String): Result<List<Product>>

    suspend fun getProductDetail(id: Int): Result<Product>
}
