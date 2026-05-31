package np.sairwv.productcatalogapp.presentation.productdetails.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import np.sairwv.productcatalogapp.R
import np.sairwv.productcatalogapp.ui.theme.DiscountRed

@Composable
fun ProductPriceBlock(
    price: Double,
    discountPercentage: Double,
    oldPrice: Double?,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (oldPrice != null && discountPercentage > 0) {
            Column {
                Text(
                    text = stringResource(R.string.product_details_price_format, price),
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.product_details_price_format, oldPrice),
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray,
                        textDecoration = TextDecoration.LineThrough
                    )
                    Box(
                        modifier = Modifier
                            .background(DiscountRed, shape = RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = stringResource(
                                R.string.product_details_discount_format,
                                discountPercentage.toInt()
                            ),
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        } else {
            Text(
                text = stringResource(R.string.product_details_price_format, price),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductPriceBlockWithDiscountPreview() {
    MaterialTheme {
        ProductPriceBlock(
            price = 850.00,
            discountPercentage = 15.0,
            oldPrice = 1000.00,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProductPriceBlockNoDiscountPreview() {
    MaterialTheme {
        ProductPriceBlock(
            price = 1200.00,
            discountPercentage = 0.0,
            oldPrice = null,
            modifier = Modifier.padding(16.dp)
        )
    }
}