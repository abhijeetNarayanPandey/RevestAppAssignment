package org.example.project.data.repository

import org.example.project.data.mappers.toDomain
import org.example.project.data.remote.api.ProductApi
import org.example.project.domain.model.Product
import org.example.project.domain.model.ProductList
import org.example.project.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val api: ProductApi
) : ProductRepository {

    override suspend fun getProducts(): ProductList {
        return api.getProducts().toDomain()
    }

    override suspend fun getProductById(id: Int): Product {
        return api.getProductById(id).toDomain()
    }

    override suspend fun searchProducts(query: String): ProductList {
        return api.searchProducts(query).toDomain()
    }
}
