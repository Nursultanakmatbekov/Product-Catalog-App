package np.sairwv.domain.usecase

import np.sairwv.domain.model.ProductsPageModel
import np.sairwv.domain.repositories.ProductsRepository

class GetProductsUseCase(
    private val repository: ProductsRepository
) {
    suspend operator fun invoke(page: Int): ProductsPageModel {
        return repository.getProducts(page = page)
    }
}