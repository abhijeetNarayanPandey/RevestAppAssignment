package org.example.project.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.presentation.product_details.ProductListEvent
import org.example.project.presentation.components.ProductItemCard
import org.example.project.presentation.wrappers.ProductListViewModelWrapperReal

@Composable
fun ProductListScreen(
    viewModel: ProductListViewModelWrapperReal = remember { ProductListViewModelWrapperReal() },
    onProductClick: (Int) -> Unit // 👈 callback passes only product.id
) {
    val state by viewModel.state.collectAsState()

    // Trigger API call once
    LaunchedEffect(Unit) {
        viewModel.onEvent(ProductListEvent.LoadProducts)
    }

    Box(modifier = Modifier.fillMaxSize()) {

        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }

        state.error?.let { error ->
            Text(
                text = "Error: $error",
                color = MaterialTheme.colors.error,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        if (!state.isLoading && state.error == null) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
            ) {
                items(state.products) { product ->
                    ProductItemCard(
                        product = product,
                        onClick = { onProductClick(product.id) } // ✅ pass product.id
                    )
                }
            }
        }
    }
}
