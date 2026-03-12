package com.sample.kmpproject.data.remote

import com.sample.kmpproject.data.remote.dto.ProductDto
import com.sample.kmpproject.data.remote.dto.ProductsResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class ProductRemoteDataSource(
    private val httpClient: HttpClient = ApiClient.httpClient,
    private val baseUrl: String = ApiClient.baseUrl(),
) {

    suspend fun getProducts(): Result<ProductsResponseDto> = runCatching {
        httpClient.get("$baseUrl/products").body<ProductsResponseDto>()
    }

    suspend fun searchProducts(query: String): Result<ProductsResponseDto> = runCatching {
        httpClient.get("$baseUrl/products/search") {
            parameter("q", query)
        }.body<ProductsResponseDto>()
    }

    suspend fun getProductById(id: Int): Result<ProductDto> = runCatching {
        httpClient.get("$baseUrl/products/$id").body<ProductDto>()
    }
}
