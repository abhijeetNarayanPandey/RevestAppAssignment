package org.example.project.domain.usecase

import org.example.project.domain.model.Product
import org.example.project.domain.repository.ProductRepository

class GetProductByIdUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: Int): Product {
        return repository.getProductById(id)
    }
}
