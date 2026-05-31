package np.sairwv.productcatalogapp.presentation.productslist.viewmodel

import np.sairwv.productcatalogapp.presentation.base.BaseViewModel
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListAction
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListEffect
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListInternalAction
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListMiddleware
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListReducer
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListScreenCommand
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListState

class ProductsListViewModel(
    middleware: ProductsListMiddleware,
    private val reducer: ProductsListReducer
) : BaseViewModel<ProductsListState, ProductsListAction, ProductsListScreenCommand, ProductsListInternalAction, ProductsListEffect>(
    initialState = ProductsListState(),
    middleware = middleware
) {

    init {
        dispatch(ProductsListAction.InitScreen)
    }

    override fun dispatch(action: ProductsListAction) {
        val command = reducer.handleAction(
            state = currentState,
            action = action,
            onStateChanged = { newState -> updateState { newState } },
            onEffect = { effect -> sendEffect(effect) }
        )
        command?.let { executeCommand(it) }
    }

    override fun reduce(
        currentState: ProductsListState,
        internalAction: ProductsListInternalAction
    ): ProductsListState {
        return reducer.reduce(currentState, internalAction)
    }
}