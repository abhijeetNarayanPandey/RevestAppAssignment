package org.example.project.domain.model

data class ProductList(
    val products: List<Product>,
    val total: Int,
    val skip: Int,
    val limit: Int
)
