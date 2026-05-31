package np.sairwv.productcatalogapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import np.sairwv.productcatalogapp.presentation.navigation.AppRoute
import np.sairwv.productcatalogapp.presentation.productcompare.screen.CompareScreen
import np.sairwv.productcatalogapp.presentation.productcompare.viewmodel.CompareViewModel
import np.sairwv.productcatalogapp.presentation.productdetails.screen.ProductDetailsScreen
import np.sairwv.productcatalogapp.presentation.productdetails.viewmodel.ProductDetailsViewModel
import np.sairwv.productcatalogapp.presentation.productslist.screen.ProductsListScreen
import np.sairwv.productcatalogapp.presentation.productslist.viewmodel.ProductsListViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = AppRoute.ProductsList
                ) {
                    composable<AppRoute.ProductsList> {
                        val viewModel: ProductsListViewModel = koinViewModel()

                        ProductsListScreen(
                            viewModel = viewModel,
                            onNavigateToDetails = { id ->
                                navController.navigate(AppRoute.ProductDetails(productId = id))
                            },
                            onNavigateToCompare = { id1, id2 ->
                                navController.navigate(AppRoute.Compare(id1 = id1, id2 = id2))
                            }
                        )
                    }

                    composable<AppRoute.Compare> { backStackEntry ->
                        val args = backStackEntry.toRoute<AppRoute.Compare>()

                        val viewModel: CompareViewModel = koinViewModel(
                            parameters = { parametersOf(args.id1, args.id2) }
                        )

                        CompareScreen(
                            id1 = args.id1,
                            id2 = args.id2,
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable<AppRoute.ProductDetails> { backStackEntry ->
                        val args = backStackEntry.toRoute<AppRoute.ProductDetails>()
                        val viewModel: ProductDetailsViewModel = koinViewModel()

                        ProductDetailsScreen(
                            productId = args.productId,
                            viewModel = viewModel,
                            onBackClick = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}