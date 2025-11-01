package org.example.project.data.remote.api

import org.example.project.data.remote.dto.ProductDto
import org.example.project.data.remote.dto.ProductListResponseDto


interface ProductApi {
    suspend fun getProducts(): ProductListResponseDto
    suspend fun getProductById(id: Int): ProductDto
    suspend fun searchProducts(query: String): ProductListResponseDto
}
