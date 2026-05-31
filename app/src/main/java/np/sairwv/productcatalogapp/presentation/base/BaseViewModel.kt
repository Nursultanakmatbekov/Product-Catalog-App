package np.sairwv.productcatalogapp.presentation.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<State, Action, Command, InternalAction, Effect>(
    initialState: State,
    private val middleware: BaseMiddleware<Command, InternalAction>
) : ViewModel() {

    private val _state = MutableStateFlow(initialState)
    val state: StateFlow<State> = _state.asStateFlow()

    private val _effect = Channel<Effect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    protected val currentState: State get() = _state.value

    abstract fun dispatch(action: Action)

    protected abstract fun reduce(currentState: State, internalAction: InternalAction): State

    protected fun updateState(block: (State) -> State) {
        _state.update(block)
    }

    protected fun sendEffect(effect: Effect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }

    protected fun executeCommand(command: Command) {
        viewModelScope.launch {
            middleware.execute(command).collect { internalAction ->
                _state.update { currentState ->
                    reduce(currentState, internalAction)
                }
            }
        }
    }
}