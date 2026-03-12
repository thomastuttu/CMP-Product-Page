package com.sample.kmpproject.domain.model

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val brand: String,
    val rating: Double,
    val thumbnailUrl: String?,
    val imageUrls: List<String>,
)
