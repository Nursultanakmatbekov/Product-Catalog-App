package np.sairwv.productcatalogapp.presentation.productcompare

import np.sairwv.domain.model.ProductModel

sealed interface CompareAction {
    data class InitScreen(val id1: Int, val id2: Int) : CompareAction
}

sealed interface CompareInternalAction {
    object Loading : CompareInternalAction
    data class Success(val products: List<ProductModel>) : CompareInternalAction
    data class Error(val message: String) : CompareInternalAction
}

sealed interface CompareEffect{}

sealed interface CompareScreenCommand {
    data class LoadProducts(val id1: Int, val id2: Int) : CompareScreenCommand
}