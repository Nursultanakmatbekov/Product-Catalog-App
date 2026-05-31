package np.sairwv.productcatalogapp.presentation.productdetails.viewmodel

import np.sairwv.productcatalogapp.presentation.base.BaseViewModel
import np.sairwv.productcatalogapp.presentation.productdetails.*

class ProductDetailsViewModel(
    middleware: ProductDetailsMiddleware,
    private val reducer: ProductDetailsReducer
) : BaseViewModel<
        ProductDetailsState,
        ProductDetailsAction,
        ProductDetailsScreenCommand,
        ProductDetailsInternalAction,
        ProductDetailsEffect
        >(
    initialState = ProductDetailsState(),
    middleware = middleware
) {

    override fun dispatch(action: ProductDetailsAction) {
        val command = reducer.handleAction(
            state = currentState,
            action = action,
            onStateChanged = { newState -> updateState { newState } },
            onEffect = { }
        )
        command?.let { executeCommand(it) }
    }

    override fun reduce(
        currentState: ProductDetailsState,
        internalAction: ProductDetailsInternalAction
    ): ProductDetailsState {
        return reducer.reduce(currentState, internalAction)
    }
}