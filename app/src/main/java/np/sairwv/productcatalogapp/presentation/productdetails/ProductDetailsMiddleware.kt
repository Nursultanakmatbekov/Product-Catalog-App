package np.sairwv.productcatalogapp.presentation.productdetails

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import np.sairwv.domain.usecase.GetProductDetailsUseCase
import np.sairwv.productcatalogapp.presentation.base.BaseMiddleware

class ProductDetailsMiddleware(
    private val getProductDetailsUseCase: GetProductDetailsUseCase
) : BaseMiddleware<ProductDetailsScreenCommand, ProductDetailsInternalAction> {

    override fun execute(command: ProductDetailsScreenCommand): Flow<ProductDetailsInternalAction> = flow {
        when (command) {
            is ProductDetailsScreenCommand.LoadProductDetails -> {
                emit(ProductDetailsInternalAction.Loading)
                try {
                    val product = getProductDetailsUseCase(id = command.productId)
                    emit(ProductDetailsInternalAction.Success(product))
                } catch (e: Exception) {
                    emit(ProductDetailsInternalAction.Error(e.localizedMessage ?: "Неудалось загрузить детали товара"))
                }
            }
        }
    }
}