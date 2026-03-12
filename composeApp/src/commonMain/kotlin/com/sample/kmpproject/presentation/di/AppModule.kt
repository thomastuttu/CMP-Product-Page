package com.sample.kmpproject.presentation.di

import com.sample.kmpproject.data.remote.ProductRemoteDataSource
import com.sample.kmpproject.data.repository.ProductRepositoryImpl
import com.sample.kmpproject.domain.repository.ProductRepository
import com.sample.kmpproject.domain.usecase.GetProductDetailUseCase
import com.sample.kmpproject.domain.usecase.GetProductsUseCase
import com.sample.kmpproject.domain.usecase.SearchProductsUseCase
import com.sample.kmpproject.presentation.productdetail.ProductDetailViewModel
import com.sample.kmpproject.presentation.productlist.ProductListViewModel

object AppModule {

    private val productRepository: ProductRepository by lazy {
        ProductRepositoryImpl(
            remoteDataSource = ProductRemoteDataSource(),
        )
    }

    private val getProductsUseCase by lazy { GetProductsUseCase(productRepository) }
    private val searchProductsUseCase by lazy { SearchProductsUseCase(productRepository) }
    private val getProductDetailUseCase by lazy { GetProductDetailUseCase(productRepository) }

    fun getProductsUseCase(): GetProductsUseCase = getProductsUseCase
    fun searchProductsUseCase(): SearchProductsUseCase = searchProductsUseCase
    fun getProductDetailUseCase(): GetProductDetailUseCase = getProductDetailUseCase

    fun productListViewModel(): ProductListViewModel = ProductListViewModel(
        getProductsUseCase = getProductsUseCase,
        searchProductsUseCase = searchProductsUseCase,
    )

    fun productDetailViewModel(productId: Int): ProductDetailViewModel = ProductDetailViewModel(
        getProductDetailUseCase = getProductDetailUseCase,
        productId = productId,
    )
}
