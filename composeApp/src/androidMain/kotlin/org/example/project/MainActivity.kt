package org.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.example.project.presentation.wrappers.ProductListViewModelWrapperReal
import org.example.project.presentation.screens.ProductDetailScreen
import org.example.project.presentation.screens.ProductListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colors.background) {
                    MainNavigation()
                }
            }
        }
    }
}

@Composable
fun MainNavigation() {
    val navController = rememberNavController()
    val viewModel: ProductListViewModelWrapperReal = viewModel()

    NavHost(
        navController = navController,
        startDestination = "productList"
    ) {
        // ✅ Product List Screen
        composable("productList") {
            ProductListScreen(
                viewModel = viewModel,
                onProductClick = { id ->
                    navController.navigate("productDetail/$id") // 👈 navigate by id only
                }
            )
        }

        // ✅ Product Detail Screen (accepts productId as Int)
        composable(
            route = "productDetail/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: -1
            ProductDetailScreen(productId = productId)
        }
    }
}
