package org.example.project.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductListResponseDto(
    val products: List<ProductDto>,
    val total: Int,
    val skip: Int,
    val limit: Int
)

@Serializable
data class ProductDto(
    val id: Int,
    val title: String,
    val description: String,
    val category: String? = null,
    val price: Double,
    val discountPercentage: Double? = null,
    val rating: Double,
    val stock: Int? = null,
    val brand: String? = null,
    val thumbnail: String? = null,
    val images: List<String>? = null
)
