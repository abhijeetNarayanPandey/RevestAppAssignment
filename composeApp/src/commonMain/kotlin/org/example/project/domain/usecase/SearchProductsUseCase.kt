package org.example.project.domain.usecase

import org.example.project.domain.model.ProductList
import org.example.project.domain.repository.ProductRepository

class SearchProductsUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(query: String): ProductList {
        return repository.searchProducts(query)
    }
}
