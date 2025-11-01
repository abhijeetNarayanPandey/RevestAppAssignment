package org.example.project.presentation.product_details

sealed class ProductListEvent {
    object LoadProducts : ProductListEvent()
    data class SearchProducts(val query: String) : ProductListEvent()
    data class SelectProduct(val id: Int) : ProductListEvent()
}
