package org.example.project.data.remote.api

import org.example.project.data.remote.dto.ProductDto
import org.example.project.data.remote.dto.ProductListResponseDto

class MockProductApi : ProductApi {

    override suspend fun getProducts(): ProductListResponseDto {
        val mockProducts = listOf(
            ProductDto(
                id = 1,
                title = "Essence Mascara Lash Princess",
                description = "The Essence Mascara Lash Princess is a popular mascara known for its volumizing and lengthening effects. Achieve dramatic lashes with this long-lasting and cruelty-free formula.",
                price = 9.99,
                discountPercentage = 7.17,
                rating = 4.94,
                stock = 5,
                brand = "Essence",
                category = "beauty",
                thumbnail = "https://cdn.dummyjson.com/product-images/1/thumbnail.jpg",
                images = listOf(
                    "https://cdn.dummyjson.com/product-images/1/1.jpg",
                    "https://cdn.dummyjson.com/product-images/1/2.jpg"
                )
            ),
            ProductDto(
                id = 2,
                title = "iPhone 15 Pro",
                description = "Apple's latest flagship with A17 Pro chip, titanium body, and an improved 48MP camera system.",
                price = 1299.0,
                discountPercentage = 5.0,
                rating = 4.9,
                stock = 15,
                brand = "Apple",
                category = "smartphones",
                thumbnail = "https://cdn.dummyjson.com/product-images/2/thumbnail.jpg",
                images = listOf(
                    "https://cdn.dummyjson.com/product-images/2/1.jpg",
                    "https://cdn.dummyjson.com/product-images/2/2.jpg"
                )
            ),
            ProductDto(
                id = 3,
                title = "Samsung Galaxy S24 Ultra",
                description = "Experience cutting-edge AI features and 200MP camera with the Samsung Galaxy S24 Ultra.",
                price = 1199.0,
                discountPercentage = 6.5,
                rating = 4.8,
                stock = 10,
                brand = "Samsung",
                category = "smartphones",
                thumbnail = "https://cdn.dummyjson.com/product-images/3/thumbnail.jpg",
                images = listOf(
                    "https://cdn.dummyjson.com/product-images/3/1.jpg",
                    "https://cdn.dummyjson.com/product-images/3/2.jpg"
                )
            ),
            ProductDto(
                id = 4,
                title = "Sony WH-1000XM5",
                description = "Industry-leading noise cancelling wireless headphones with premium sound and comfort.",
                price = 399.99,
                discountPercentage = 8.0,
                rating = 4.7,
                stock = 20,
                brand = "Sony",
                category = "audio",
                thumbnail = "https://cdn.dummyjson.com/product-images/4/thumbnail.jpg",
                images = listOf(
                    "https://cdn.dummyjson.com/product-images/4/1.jpg",
                    "https://cdn.dummyjson.com/product-images/4/2.jpg"
                )
            )
        )

        return ProductListResponseDto(
            products = mockProducts,
            total = mockProducts.size,
            skip = 0,
            limit = mockProducts.size
        )
    }

    override suspend fun getProductById(id: Int): ProductDto {
        return getProducts().products.firstOrNull { it.id == id }
            ?: throw Exception("Product not found")
    }

    override suspend fun searchProducts(query: String): ProductListResponseDto {
        val results = getProducts().products.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.description.contains(query, ignoreCase = true)
        }

        return ProductListResponseDto(
            products = results,
            total = results.size,
            skip = 0,
            limit = results.size
        )
    }
}
