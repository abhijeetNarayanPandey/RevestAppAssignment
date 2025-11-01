package org.example.project.data.mappers

import org.example.project.data.remote.dto.ProductListResponseDto
import org.example.project.domain.model.ProductList

fun ProductListResponseDto.toDomain(): ProductList {
    return ProductList(
        products = products.map { it.toDomain() },
        total = total,
        skip = skip,
        limit = limit
    )
}