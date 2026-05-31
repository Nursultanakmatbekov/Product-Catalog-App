package np.sairwv.productcatalogapp.presentation.productdetails

import np.sairwv.domain.model.ProductModel

data class ProductDetailsState(
    val isLoading: Boolean = false,
    val product: ProductModel? = null,
    val oldPrice: Double? = null,
    val errorMessage: String? = null
)