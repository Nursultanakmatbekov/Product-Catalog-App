package np.sairwv.productcatalogapp.presentation.base

interface BaseReducer<State, InternalAction> {

    fun reduce(state: State, action: InternalAction): State
}