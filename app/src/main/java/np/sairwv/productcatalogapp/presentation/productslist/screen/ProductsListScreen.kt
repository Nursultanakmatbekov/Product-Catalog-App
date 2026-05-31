package np.sairwv.productcatalogapp.presentation.productslist.screen

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.collectLatest
import np.sairwv.domain.model.ProductModel
import np.sairwv.productcatalogapp.R
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListAction
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListEffect
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListState
import np.sairwv.productcatalogapp.presentation.productslist.components.ErrorView
import np.sairwv.productcatalogapp.presentation.productslist.components.PaginationFooter
import np.sairwv.productcatalogapp.presentation.productslist.components.ProductCard
import np.sairwv.productcatalogapp.presentation.productslist.viewmodel.ProductsListViewModel

@Composable
fun ProductsListScreen(
    viewModel: ProductsListViewModel,
    onNavigateToDetails: (Int) -> Unit,
    onNavigateToCompare: (Int, Int) -> Unit
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                is ProductsListEffect.NavigateToDetails -> {
                    onNavigateToDetails(effect.productId)
                }

                is ProductsListEffect.NavigateToCompare -> {
                    onNavigateToCompare(effect.id1, effect.id2)
                }

                is ProductsListEffect.ShowToast -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    ProductsListContent(
        state = state,
        onAction = { action -> viewModel.dispatch(action) },
        onNavigateToCompare = { id1, id2 -> onNavigateToCompare(id1, id2) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductsListContent(
    state: ProductsListState,
    onAction: (ProductsListAction) -> Unit,
    onNavigateToCompare: (Int, Int) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        stringResource(R.string.product_list_title),
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    BadgedBox(
                        badge = {
                            if (state.shouldShowBadge) {
                                Badge { Text(state.badgeText) }
                            }
                        },
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .clickable(enabled = state.isCompareButtonEnabled) {
                                onAction(ProductsListAction.OnNavigateToCompareClicked)
                            }
                    ) {
                        Text(
                            text = if (state.shouldShowBadge) {
                                stringResource(
                                    R.string.product_list_compare_count,
                                    state.selectedProductsForCompare.size
                                )
                            } else {
                                stringResource(R.string.product_list_compare)
                            },
                            color = if (state.isCompareButtonEnabled)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = if (state.isCompareButtonEnabled) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            )
        },
        bottomBar = {
            PaginationFooter(
                currentPage = state.currentPage,
                isNextEnabled = state.isNextAvailable && !state.isLoading,
                isPrevEnabled = state.currentPage > 1 && !state.isLoading,
                onNext = { onAction(ProductsListAction.OnNextPageClicked) },
                onPrev = { onAction(ProductsListAction.OnPreviousPageClicked) }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            when {
                state.isLoading -> CircularProgressIndicator()

                state.errorMessage != null -> ErrorView(
                    message = state.errorMessage,
                    onRetry = { onAction(ProductsListAction.InitScreen) }
                )

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(state.products, key = { it.id }) { product ->

                            val isProductSelected = product.id in state.selectedProductIds

                            key(product.id) {
                                ProductCard(
                                    product = product,
                                    isSelected = isProductSelected,
                                    onClick = {
                                        onAction(ProductsListAction.OnProductClicked(product.id))
                                    },
                                    onCompareClick = {
                                        onAction(ProductsListAction.OnProductCompareClicked(product))
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductsListScreenSuccessPreview() {
    val mockProducts = listOf(
        ProductModel(
            id = 1,
            title = "iPhone 15 Pro",
            description = "Флагманский девайс с отличной камерой и титановым корпусом.",
            category = "smartphones",
            price = 999.0,
            discountPercentage = 10.5,
            rating = 4.8,
            stock = 45,
            imageUrl = ""
        ),
        ProductModel(
            id = 2,
            title = "MacBook Pro M3",
            description = "Мощное решение для профессиональной работы, дизайна и программирования.",
            category = "laptops",
            price = 1999.0,
            discountPercentage = 5.0,
            rating = 4.9,
            stock = 12,
            imageUrl = ""
        ),
        ProductModel(
            id = 3,
            title = "Apple Watch Ultra 2",
            description = "Умные часы для экстремального спорта и мониторинга здоровья.",
            category = "smartwatches",
            price = 799.0,
            discountPercentage = 0.0,
            rating = 4.7,
            stock = 20,
            imageUrl = ""
        )
    )

    MaterialTheme {
        ProductsListContent(
            state = ProductsListState(
                products = mockProducts,
                currentPage = 1,
                isNextAvailable = true,
                isLoading = false
            ),
            onAction = {},
            onNavigateToCompare = { _, _ -> }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProductsListScreenLoadingPreview() {
    MaterialTheme {
        ProductsListContent(
            state = ProductsListState(isLoading = true),
            onAction = {},
            onNavigateToCompare = { _, _ -> }
        )
    }
}