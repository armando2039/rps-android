package com.example.rps.ui.navigation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.rps.data.remote.NetworkModule
import com.example.rps.data.repository.RpsRepository
import com.example.rps.ui.screens.CatalogScreen
import com.example.rps.ui.screens.RpsScreen
import com.example.rps.viewmodel.RpsViewModel
import com.example.rps.viewmodel.RpsViewModelFactory

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    Scaffold { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Routes.CATALOG,
            modifier = modifier
        ) {
            composable(Routes.CATALOG) {
                CatalogScreen(
                    onOpenRps = { navController.navigate(Routes.RPS) },
                    paddingValues = paddingValues
                )
            }
            composable(Routes.RPS) {
                val repository = RpsRepository(NetworkModule.rpsApi)
                val vmFactory = RpsViewModelFactory(repository)
                val viewModel: RpsViewModel = viewModel(factory = vmFactory)
                RpsScreen(viewModel = viewModel, paddingValues = paddingValues)
            }
        }
    }
}
