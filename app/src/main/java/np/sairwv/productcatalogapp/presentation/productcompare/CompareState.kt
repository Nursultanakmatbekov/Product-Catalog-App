package np.sairwv.productcatalogapp.presentation.productcompare

import np.sairwv.domain.model.ProductModel

data class CompareState(
    val products: List<ProductModel> = emptyList(),
    val isLoading: Boolean = false
)