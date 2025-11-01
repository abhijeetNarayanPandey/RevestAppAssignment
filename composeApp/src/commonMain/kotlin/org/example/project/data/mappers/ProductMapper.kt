package org.example.project.data.mappers

import org.example.project.data.remote.dto.ProductDto
import org.example.project.domain.model.Product

fun ProductDto.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        description = description,
        price = price,
        brand = brand,
        category = category,
        rating = rating,
        thumbnail = thumbnail
    )
}

