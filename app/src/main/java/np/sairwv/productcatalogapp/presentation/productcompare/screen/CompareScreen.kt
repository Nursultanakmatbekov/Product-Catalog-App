package np.sairwv.productcatalogapp.presentation.productcompare.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import np.sairwv.productcatalogapp.R
import np.sairwv.productcatalogapp.presentation.productcompare.CompareAction
import np.sairwv.productcatalogapp.presentation.productcompare.CompareState
import np.sairwv.productcatalogapp.presentation.productcompare.viewmodel.CompareViewModel

@Composable
fun CompareScreen(
    id1: Int,
    id2: Int,
    viewModel: CompareViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.dispatch(CompareAction.InitScreen(id1, id2))
    }

    CompareContent(state = state, onBack = onBack)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompareContent(state: CompareState, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.compare_title),
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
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
                .padding(padding)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (state.products.size == 2) {
                val p1 = state.products[0]
                val p2 = state.products[1]

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                    ) {
                        Spacer(Modifier.weight(0.3f))
                        Text(
                            stringResource(R.string.compare_product_1),
                            Modifier.weight(0.35f),
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            stringResource(R.string.compare_product_2),
                            Modifier.weight(0.35f),
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Row(
                        Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .padding(vertical = 8.dp)
                    ) {
                        Spacer(Modifier.weight(0.5f))
                        AsyncImage(
                            model = p1.imageUrl,
                            contentDescription = null,
                            Modifier.weight(1f)
                        )
                        AsyncImage(
                            model = p2.imageUrl,
                            contentDescription = null,
                            Modifier.weight(1f)
                        )
                    }

                    CompareRow(stringResource(R.string.compare_row_title), p1.title, p2.title)
                    CompareRow(
                        stringResource(R.string.compare_row_category),
                        p1.category,
                        p2.category
                    )
                    CompareRow(
                        stringResource(R.string.compare_row_price),
                        stringResource(R.string.product_details_price_format, p1.price),
                        stringResource(R.string.product_details_price_format, p2.price)
                    )
                    CompareRow(
                        stringResource(R.string.compare_row_discount),
                        stringResource(
                            R.string.product_details_discount_format,
                            p1.discountPercentage.toInt()
                        ),
                        stringResource(
                            R.string.product_details_discount_format,
                            p2.discountPercentage.toInt()
                        )
                    )
                    CompareRow(
                        stringResource(R.string.compare_row_rating),
                        p1.rating.toString(), p2.rating.toString()
                    )
                    CompareRow(
                        stringResource(R.string.compare_row_stock),
                        p1.stock.toString(), p2.stock.toString()
                    )
                }
            }
        }
    }
}

@Composable
fun CompareRow(label: String, value1: String, value2: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            modifier = Modifier
                .weight(0.3f)
                .padding(end = 8.dp),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )

        Text(
            value1,
            modifier = Modifier.weight(0.35f),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            value2,
            modifier = Modifier.weight(0.35f),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium
        )
    }
    HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
}