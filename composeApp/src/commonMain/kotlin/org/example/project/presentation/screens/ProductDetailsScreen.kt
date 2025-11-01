package org.example.project.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.presentation.wrappers.ProductListViewModelWrapperReal

@Composable
fun ProductDetailScreen(
    productId: Int,
    viewModel: ProductListViewModelWrapperReal = ProductListViewModelWrapperReal()
) {
    val state by viewModel.state.collectAsState()
    val product = state.products.find { it.id == productId }

    if (product == null) {
        Text(
            text = "Product not found!",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(16.dp)
        )
        return
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = product.title,
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = product.description,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "₹${product.price}",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}
