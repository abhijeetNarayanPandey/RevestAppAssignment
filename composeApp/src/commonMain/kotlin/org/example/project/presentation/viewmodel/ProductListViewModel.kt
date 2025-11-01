package org.example.project.presentation.viewmodel

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.domain.usecase.GetProductsUseCase
import org.example.project.domain.usecase.SearchProductsUseCase
import org.example.project.presentation.product_details.ProductListEvent
import org.example.project.presentation.product_details.ProductListState

class ProductListViewModel(
    private val getProductsUseCase: GetProductsUseCase,
    private val searchProductsUseCase: SearchProductsUseCase
) {

    private val viewModelScope = CoroutineScope(Dispatchers.Default)

    private val _state = MutableStateFlow(ProductListState())
    val state: StateFlow<ProductListState> = _state

    fun onEvent(event: ProductListEvent) {
        when (event) {
            is ProductListEvent.LoadProducts -> loadProducts()
            is ProductListEvent.SearchProducts -> searchProducts(event.query)
            is ProductListEvent.SelectProduct -> selectProduct(event.id)
        }
    }

    private fun loadProducts() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            try {
                val productList = getProductsUseCase()
                _state.update {
                    it.copy(
                        isLoading = false,
                        products = productList.products,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Something went wrong while loading products."
                    )
                }
            }
        }
    }

    private fun searchProducts(query: String) {
        if (query.isBlank()) {
            // If query is empty → reload all products
            loadProducts()
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, searchQuery = query, error = null) }

            try {
                val productList = searchProductsUseCase(query)
                _state.update {
                    it.copy(
                        isLoading = false,
                        products = productList.products,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Something went wrong while searching products."
                    )
                }
            }
        }
    }

    private fun selectProduct(id: Int) {
        // Later you can implement navigation or detail logic here
        println("Selected product ID: $id")
    }
}
