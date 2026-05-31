package np.sairwv.productcatalogapp.presentation.productcompare

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import np.sairwv.domain.usecase.GetProductDetailsUseCase
import np.sairwv.productcatalogapp.presentation.base.BaseMiddleware

class CompareMiddleware(
    private val getProductUseCase: GetProductDetailsUseCase
) : BaseMiddleware<CompareScreenCommand, CompareInternalAction> {

    override fun execute(command: CompareScreenCommand): Flow<CompareInternalAction> = flow {
        when (command) {
            is CompareScreenCommand.LoadProducts -> {
                emit(CompareInternalAction.Loading)
                try {
                    coroutineScope {
                        val deferred1 = async { getProductUseCase(command.id1) }
                        val deferred2 = async { getProductUseCase(command.id2) }

                        val list = listOf(deferred1.await(), deferred2.await())
                        emit(CompareInternalAction.Success(list))
                    }
                } catch (e: Exception) {
                    emit(CompareInternalAction.Error(e.message ?: "Unknown error"))
                }
            }
        }
    }
}