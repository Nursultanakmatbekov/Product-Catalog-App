package np.sairwv.productcatalogapp.presentation.productslist

import np.sairwv.domain.model.ProductModel

data class ProductsListState(
    val isLoading: Boolean = false,
    val products: List<ProductModel> = emptyList(),
    val errorMessage: String? = null,
    val currentPage: Int = 1,
    val isNextAvailable: Boolean = true,

    val selectedProductsForCompare: List<ProductModel> = emptyList(),
    val selectedProductIds: Set<Int> = emptySet(),

    val isCompareButtonEnabled: Boolean = false,
    val compareButtonText: String = "",
    val shouldShowBadge: Boolean = false,
    val badgeText: String = ""
)