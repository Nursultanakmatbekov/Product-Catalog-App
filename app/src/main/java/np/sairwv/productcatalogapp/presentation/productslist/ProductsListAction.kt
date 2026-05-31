package np.sairwv.productcatalogapp.presentation.productslist

import np.sairwv.domain.model.ProductModel
import np.sairwv.domain.model.ProductsPageModel

sealed interface ProductsListInternalAction {
    object Loading : ProductsListInternalAction
    data class Success(val pageData: ProductsPageModel) : ProductsListInternalAction
    data class Error(val message: String) : ProductsListInternalAction
}

sealed interface ProductsListAction {
    object InitScreen : ProductsListAction
    object OnNextPageClicked : ProductsListAction
    object OnPreviousPageClicked : ProductsListAction
    data class OnProductCompareClicked(val product: ProductModel) : ProductsListAction
    data class OnProductClicked(val productId: Int) : ProductsListAction

    data object OnNavigateToCompareClicked : ProductsListAction
}

sealed interface ProductsListEffect {
    data class NavigateToDetails(val productId: Int) : ProductsListEffect

    data class NavigateToCompare(val id1: Int, val id2: Int) : ProductsListEffect

    data class ShowToast(val message: String) : ProductsListEffect
}

sealed interface ProductsListScreenCommand {
    data class LoadProductsPage(val page: Int) : ProductsListScreenCommand
}
