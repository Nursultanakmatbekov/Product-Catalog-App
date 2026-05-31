package np.sairwv.productcatalogapp.presentation.base

import kotlinx.coroutines.flow.Flow

interface BaseMiddleware<Command, InternalAction> {
    fun execute(command: Command): Flow<InternalAction>
}