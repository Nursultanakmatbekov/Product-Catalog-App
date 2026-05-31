package np.sairwv.domain.model

data class ProductsPageModel(
    val products: List<ProductModel>,
    val isNextAvailable: Boolean
)