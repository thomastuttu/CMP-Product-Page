package com.sample.kmpproject.data.repository

import com.sample.kmpproject.data.remote.ProductRemoteDataSource
import com.sample.kmpproject.data.remote.dto.ProductDto
import com.sample.kmpproject.domain.model.Product
import com.sample.kmpproject.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val remoteDataSource: ProductRemoteDataSource = ProductRemoteDataSource(),
) : ProductRepository {

    override suspend fun getProducts(): Result<List<Product>> {
        return remoteDataSource.getProducts()
            .map { it.products.map(ProductDto::toDomain) }
    }

    override suspend fun searchProducts(query: String): Result<List<Product>> {
        return remoteDataSource.searchProducts(query)
            .map { it.products.map(ProductDto::toDomain) }
    }

    override suspend fun getProductDetail(id: Int): Result<Product> {
        return remoteDataSource.getProductById(id).map(ProductDto::toDomain)
    }
}

private fun ProductDto.toDomain(): Product = Product(
    id = id,
    title = title,
    description = description.orEmpty(),
    price = price,
    brand = brand.orEmpty(),
    rating = rating ?: 0.0,
    thumbnailUrl = thumbnail,
    imageUrls = images.orEmpty(),
)
