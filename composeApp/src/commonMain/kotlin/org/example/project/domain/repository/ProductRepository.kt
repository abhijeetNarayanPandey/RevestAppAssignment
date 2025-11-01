package org.example.project.domain.repository

import org.example.project.domain.model.Product
import org.example.project.domain.model.ProductList

interface ProductRepository {
    suspend fun getProducts(): ProductList
    suspend fun getProductById(id: Int): Product
    suspend fun searchProducts(query: String): ProductList
}
