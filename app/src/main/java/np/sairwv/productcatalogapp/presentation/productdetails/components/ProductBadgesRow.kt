package np.sairwv.productcatalogapp.presentation.productdetails.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import np.sairwv.productcatalogapp.R
import np.sairwv.productcatalogapp.ui.theme.StarGold

@Composable
fun ProductBadgesRow(
    rating: Double,
    stock: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SuggestionChip(
            onClick = {},
            label = {
                Text(
                    text = stringResource(R.string.product_details_rating, rating),
                    fontWeight = FontWeight.Medium
                )
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = StarGold,
                    modifier = Modifier.size(16.dp)
                )
            }
        )

        SuggestionChip(
            onClick = {},
            label = {
                Text(
                    text = if (stock > 0) {
                        stringResource(R.string.product_details_in_stock, stock)
                    } else {
                        stringResource(R.string.product_details_out_of_stock)
                    },
                    fontWeight = FontWeight.Medium
                )
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProductBadgesRowPreview() {
    MaterialTheme {
        ProductBadgesRow(
            rating = 4.8,
            stock = 15,
            modifier = Modifier.padding(16.dp)
        )
    }
}