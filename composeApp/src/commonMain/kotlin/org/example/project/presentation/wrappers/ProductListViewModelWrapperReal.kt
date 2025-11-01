package org.example.project.presentation.wrappers
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.example.project.data.remote.api.ProductApiImpl
import org.example.project.data.repository.ProductRepositoryImpl
import org.example.project.domain.usecase.GetProductsUseCase
import org.example.project.domain.usecase.SearchProductsUseCase
import org.example.project.presentation.product_details.ProductListEvent
import org.example.project.presentation.product_details.ProductListState
import org.example.project.presentation.viewmodel.ProductListViewModel
import org.example.project.core.httpClientProvider

class ProductListViewModelWrapperReal : ViewModel() {

    private val api = ProductApiImpl(httpClientProvider())
    private val repository = ProductRepositoryImpl(api)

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
