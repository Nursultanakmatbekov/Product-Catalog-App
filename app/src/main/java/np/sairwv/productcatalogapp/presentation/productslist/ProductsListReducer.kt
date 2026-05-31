package np.sairwv.productcatalogapp.presentation.productslist

import np.sairwv.productcatalogapp.presentation.base.BaseReducer

class ProductsListReducer : BaseReducer<ProductsListState, ProductsListInternalAction> {

    override fun reduce(
        state: ProductsListState,
        action: ProductsListInternalAction
    ): ProductsListState {
        return when (action) {
            is ProductsListInternalAction.Loading -> {
                state.copy(isLoading = true, errorMessage = null)
            }

            is ProductsListInternalAction.Success -> {
                state.copy(
                    isLoading = false,
                    products = action.pageData.products,
                    isNextAvailable = action.pageData.isNextAvailable,
                    errorMessage = null
                )
            }

            is ProductsListInternalAction.Error -> {
                state.copy(
                    isLoading = false,
                    errorMessage = action.message
                )
            }
        }
    }

    fun handleAction(
        state: ProductsListState,
        action: ProductsListAction,
        onStateChanged: (ProductsListState) -> Unit,
        onEffect: (ProductsListEffect) -> Unit
    ): ProductsListScreenCommand? {
        return when (action) {
            is ProductsListAction.InitScreen -> {
                ProductsListScreenCommand.LoadProductsPage(page = state.currentPage)
            }

            is ProductsListAction.OnNextPageClicked -> {
                if (state.isNextAvailable) {
                    val nextPage = state.currentPage + 1
                    onStateChanged(state.copy(currentPage = nextPage, isLoading = true))
                    ProductsListScreenCommand.LoadProductsPage(page = nextPage)
                } else null
            }

            is ProductsListAction.OnPreviousPageClicked -> {
                if (state.currentPage > 1) {
                    val prevPage = state.currentPage - 1
                    onStateChanged(state.copy(currentPage = prevPage, isLoading = true))
                    ProductsListScreenCommand.LoadProductsPage(page = prevPage)
                } else null
            }

            is ProductsListAction.OnProductCompareClicked -> {
                val currentSelected = state.selectedProductsForCompare
                val product = action.product

                val updatedList = when {
                    currentSelected.any { it.id == product.id } -> {
                        currentSelected.filterNot { it.id == product.id }
                    }

                    currentSelected.size < 2 -> {
                        currentSelected + product
                    }

                    else -> {
                        onEffect(ProductsListEffect.ShowToast("Можно выбрать только 2 товара!"))
                        currentSelected
                    }
                }

                val count = updatedList.size

                onStateChanged(
                    state.copy(
                        selectedProductsForCompare = updatedList,
                        selectedProductIds = updatedList.map { it.id }.toSet(),
                        isCompareButtonEnabled = count == 2,
                        shouldShowBadge = count > 0,
                        badgeText = count.toString(),
                    )
                )
                null
            }

            is ProductsListAction.OnNavigateToCompareClicked -> {
                val selected = state.selectedProductsForCompare
                if (selected.size == 2) {
                    onEffect(ProductsListEffect.NavigateToCompare(selected[0].id, selected[1].id))
                }
                null
            }

            is ProductsListAction.OnProductClicked -> {
                onEffect(ProductsListEffect.NavigateToDetails(productId = action.productId))
                null
            }
        }
    }
}