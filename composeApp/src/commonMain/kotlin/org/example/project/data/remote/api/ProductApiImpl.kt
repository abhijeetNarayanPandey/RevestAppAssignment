package org.example.project.data.remote.api

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import org.example.project.data.remote.dto.ProductDto
import org.example.project.data.remote.dto.ProductListResponseDto

class ProductApiImpl(
    private val client: HttpClient
) : ProductApi {

    private val baseUrl = "https://dummyjson.com/products"

    override suspend fun getProducts(): ProductListResponseDto {
        return client.get(baseUrl).body()
    }

    override suspend fun getProductById(id: Int): ProductDto {
        return client.get("$baseUrl/$id").body()
    }

    override suspend fun searchProducts(query: String): ProductListResponseDto {
        return client.get("$baseUrl/search") {
            parameter("q", query)
        }.body()
    }
}

