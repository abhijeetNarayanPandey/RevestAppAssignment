package org.example.project.domain.usecase

import org.example.project.domain.model.ProductList
import org.example.project.domain.repository.ProductRepository

class GetProductsUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(): ProductList {
        return repository.getProducts()
    }
}
