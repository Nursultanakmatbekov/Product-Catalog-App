package np.sairwv.productcatalogapp.presentation.productdetails

import np.sairwv.productcatalogapp.presentation.base.BaseReducer

class ProductDetailsReducer : BaseReducer<ProductDetailsState, ProductDetailsInternalAction> {

    private var currentProductId: Int? = null

    override fun reduce(
        state: ProductDetailsState,
        action: ProductDetailsInternalAction
    ): ProductDetailsState {
        return when (action) {

            is ProductDetailsInternalAction.Loading -> {
                state.copy(isLoading = true, errorMessage = null)
            }

            is ProductDetailsInternalAction.Success -> {
                val product = action.product
                val calculatedOldPrice = if (product.discountPercentage > 0) {
                    product.price / (1 - (product.discountPercentage / 100))
                } else null

                state.copy(
                    isLoading = false,
                    product = product,
                    oldPrice = calculatedOldPrice,
                    errorMessage = null
                )
            }

            is ProductDetailsInternalAction.Error -> {
                state.copy(
                    isLoading = false,
                    errorMessage = action.message
                )
            }
        }
    }

    fun handleAction(
        state: ProductDetailsState,
        action: ProductDetailsAction,
        onStateChanged: (ProductDetailsState) -> Unit,
        onEffect: (ProductDetailsEffect) -> Unit
    ): ProductDetailsScreenCommand? {
        return when (action) {
            is ProductDetailsAction.InitScreen -> {
                currentProductId = action.productId
                onStateChanged(state.copy(isLoading = true, errorMessage = null))
                ProductDetailsScreenCommand.LoadProductDetails(productId = action.productId)
            }

            is ProductDetailsAction.OnRetryClicked -> {
                currentProductId?.let { id ->
                    onStateChanged(state.copy(isLoading = true, errorMessage = null))
                    ProductDetailsScreenCommand.LoadProductDetails(productId = id)
                }
            }
        }
    }
}