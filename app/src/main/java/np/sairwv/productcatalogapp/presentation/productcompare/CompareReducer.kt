package np.sairwv.productcatalogapp.presentation.productcompare

import np.sairwv.productcatalogapp.presentation.base.BaseReducer

class CompareReducer : BaseReducer<CompareState, CompareInternalAction> {

    override fun reduce(state: CompareState, action: CompareInternalAction): CompareState {
        return when (action) {
            is CompareInternalAction.Loading -> state.copy(isLoading = true)
            is CompareInternalAction.Success -> state.copy(
                products = action.products,
                isLoading = false
            )

            is CompareInternalAction.Error -> state.copy(isLoading = false)
        }
    }

    fun handleAction(
        state: CompareState,
        action: CompareAction,
        onStateChanged: (CompareState) -> Unit,
        onEffect: (CompareEffect) -> Unit
    ): CompareScreenCommand? {
        return when (action) {
            is CompareAction.InitScreen -> {
                onStateChanged(state.copy(isLoading = true))
                CompareScreenCommand.LoadProducts(action.id1, action.id2)
            }
        }
    }
}