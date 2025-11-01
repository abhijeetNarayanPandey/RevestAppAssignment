// androidMain/presentation/ProductListScreen/ProductListViewModelWrapper.kt
package org.example.project.presentation.wrappers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.example.project.data.remote.api.MockProductApi
import org.example.project.data.repository.ProductRepositoryImpl
import org.example.project.domain.usecase.GetProductsUseCase
import org.example.project.domain.usecase.SearchProductsUseCase
import org.example.project.presentation.product_details.ProductListEvent
import org.example.project.presentation.product_details.ProductListState
import org.example.project.presentation.viewmodel.ProductListViewModel

class ProductListViewModelWrapper : ViewModel() {

    private val repository = ProductRepositoryImpl(
        MockProductApi() // ✅ use mock data instead of real API
    )

    private val sharedViewModel = ProductListViewModel(
        getProductsUseCase = GetProductsUseCase(repository),
        searchProductsUseCase = SearchProductsUseCase(repository)
    )

    val state: StateFlow<ProductListState> = sharedViewModel.state

    fun onEvent(event: ProductListEvent) {
        viewModelScope.launch {
            sharedViewModel.onEvent(event)
        }
    }
}
