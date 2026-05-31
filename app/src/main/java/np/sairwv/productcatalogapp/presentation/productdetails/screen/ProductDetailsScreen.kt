package np.sairwv.productcatalogapp.presentation.productdetails.screen

import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import np.sairwv.domain.model.ProductModel
import np.sairwv.productcatalogapp.R
import np.sairwv.productcatalogapp.presentation.productdetails.ProductDetailsAction
import np.sairwv.productcatalogapp.presentation.productdetails.ProductDetailsState
import np.sairwv.productcatalogapp.presentation.productdetails.components.ProductBadgesRow
import np.sairwv.productcatalogapp.presentation.productdetails.components.ProductHeaderImage
import np.sairwv.productcatalogapp.presentation.productdetails.components.ProductPriceBlock
import np.sairwv.productcatalogapp.presentation.productdetails.viewmodel.ProductDetailsViewModel
import np.sairwv.productcatalogapp.presentation.productslist.components.ErrorView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsScreen(
    productId: Int,
    viewModel: ProductDetailsViewModel,
    onBackClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(productId) {
        viewModel.dispatch(ProductDetailsAction.InitScreen(productId))
    }

    ProductDetailsContent(
        state = state,
        onBackClick = onBackClick,
        onRetryClick = { viewModel.dispatch(ProductDetailsAction.OnRetryClicked) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsContent(
    state: ProductDetailsState,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.product_details_title), fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                }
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
                    onRetry = onRetryClick
                )

                state.product != null -> {
                    ProductDetailsDetailsBlock(
                        product = state.product,
                        oldPrice = state.oldPrice
                    )
                }
            }
        }
    }
}

@Composable
fun ProductDetailsDetailsBlock(product: ProductModel,oldPrice: Double?) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ProductHeaderImage(imageUrl = product.imageUrl)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = product.category.uppercase(),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = product.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                lineHeight = 32.sp
            )

            ProductBadgesRow(rating = product.rating, stock = product.stock)

            HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant, thickness = 1.dp)

            ProductPriceBlock(price = product.price, discountPercentage = product.discountPercentage,oldPrice = oldPrice)

            HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant, thickness = 1.dp)

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = stringResource(R.string.product_details_description_title),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = product.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 24.sp
                )
            }
        }
    }
}

@Preview(name = "Деталка - Темная тема", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun ProductDetailsScreenSuccessPreview() {
    val mockProduct = ProductModel(
        id = 42,
        title = "Беспроводные наушники Sony WH-1000XM5",
        description = "Технология активного шумоподавления премиум-класса. Новые процессоры Integrated Processor V1 раскрывают весь потенциал звука. До 30 часов автономной работы для прослушивания музыки в путешествиях.",
        category = "Аудиотехника",
        price = 349.99,
        discountPercentage = 15.0,
        rating = 4.9,
        stock = 14,
        imageUrl = ""
    )

    MaterialTheme {
        ProductDetailsContent(
            state = ProductDetailsState(product = mockProduct, isLoading = false),
            onBackClick = {},
            onRetryClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProductDetailsScreenLoadingPreview() {
    MaterialTheme {
        ProductDetailsContent(
            state = ProductDetailsState(isLoading = true),
            onBackClick = {},
            onRetryClick = {}
        )
    }
}