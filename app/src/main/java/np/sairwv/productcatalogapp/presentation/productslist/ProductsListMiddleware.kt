package np.sairwv.productcatalogapp.presentation.productslist

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import np.sairwv.domain.usecase.GetProductsUseCase
import np.sairwv.productcatalogapp.presentation.base.BaseMiddleware

class ProductsListMiddleware(
    private val getProductsUseCase: GetProductsUseCase
) : BaseMiddleware<ProductsListScreenCommand, ProductsListInternalAction> {

    override fun execute(command: ProductsListScreenCommand): Flow<ProductsListInternalAction> =
        flow {
            when (command) {
                is ProductsListScreenCommand.LoadProductsPage -> {
                    emit(ProductsListInternalAction.Loading)
                    try {
                        val pageData = getProductsUseCase(page = command.page)
                        emit(ProductsListInternalAction.Success(pageData))
                    } catch (e: Exception) {
                        emit(
                            ProductsListInternalAction.Error(
                                e.localizedMessage ?: "Неизвестная ошибка"
                            )
                        )
                    }
                }
            }
        }
}