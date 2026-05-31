package np.sairwv.productcatalogapp.presentation.productslist.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import np.sairwv.productcatalogapp.R

@Composable
fun PaginationFooter(
    currentPage: Int,
    isNextEnabled: Boolean,
    isPrevEnabled: Boolean,
    onNext: () -> Unit,
    onPrev: () -> Unit
) {
    Surface(tonalElevation = 2.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(onClick = onPrev, enabled = isPrevEnabled) {
                Text(stringResource(R.string.back))
            }
            Text(
                text = stringResource(R.string.product_list_pagination_page, currentPage),
                fontWeight = FontWeight.Medium
            )
            OutlinedButton(onClick = onNext, enabled = isNextEnabled) {
                Text(stringResource(R.string.product_list_pagination_forward))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PaginationFooterFirstPreview() {
    MaterialTheme {
        PaginationFooter(
            currentPage = 1,
            isNextEnabled = true,
            isPrevEnabled = false,
            onNext = {},
            onPrev = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PaginationFooterMiddlePreview() {
    MaterialTheme {
        PaginationFooter(
            currentPage = 3,
            isNextEnabled = true,
            isPrevEnabled = true,
            onNext = {},
            onPrev = {}
        )
    }
}