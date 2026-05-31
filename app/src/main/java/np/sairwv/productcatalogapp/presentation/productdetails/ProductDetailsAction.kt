package np.sairwv.productcatalogapp.presentation.productdetails

import np.sairwv.domain.model.ProductModel

sealed interface ProductDetailsAction {
    data class InitScreen(val productId: Int) : ProductDetailsAction
    object OnRetryClicked : ProductDetailsAction
}

sealed interface ProductDetailsInternalAction {
    object Loading : ProductDetailsInternalAction
    data class Success(val product: ProductModel) : ProductDetailsInternalAction
    data class Error(val message: String) : ProductDetailsInternalAction
}

sealed interface ProductDetailsEffect{}

sealed interface ProductDetailsScreenCommand {
    data class LoadProductDetails(val productId: Int) : ProductDetailsScreenCommand
}