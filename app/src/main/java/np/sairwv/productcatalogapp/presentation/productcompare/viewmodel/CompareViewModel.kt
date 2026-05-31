package np.sairwv.productcatalogapp.presentation.productcompare.viewmodel

import np.sairwv.productcatalogapp.presentation.base.BaseViewModel
import np.sairwv.productcatalogapp.presentation.productcompare.CompareAction
import np.sairwv.productcatalogapp.presentation.productcompare.CompareEffect
import np.sairwv.productcatalogapp.presentation.productcompare.CompareInternalAction
import np.sairwv.productcatalogapp.presentation.productcompare.CompareMiddleware
import np.sairwv.productcatalogapp.presentation.productcompare.CompareReducer
import np.sairwv.productcatalogapp.presentation.productcompare.CompareScreenCommand
import np.sairwv.productcatalogapp.presentation.productcompare.CompareState

class CompareViewModel(
    middleware: CompareMiddleware,
    private val reducer: CompareReducer
) : BaseViewModel<
        CompareState,
        CompareAction,
        CompareScreenCommand,
        CompareInternalAction,
        CompareEffect
        >(
    initialState = CompareState(),
    middleware = middleware
) {

    override fun dispatch(action: CompareAction) {
        val command = reducer.handleAction(
            state = currentState,
            action = action,
            onStateChanged = { newState -> updateState { newState } },
            onEffect = { effect -> sendEffect(effect) }
        )
        command?.let { executeCommand(it) }
    }

    override fun reduce(
        currentState: CompareState,
        internalAction: CompareInternalAction
    ): CompareState {
        return reducer.reduce(currentState, internalAction)
    }
}