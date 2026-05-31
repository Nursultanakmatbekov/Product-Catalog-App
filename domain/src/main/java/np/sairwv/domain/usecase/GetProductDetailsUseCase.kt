package np.sairwv.domain.usecase

import np.sairwv.domain.model.ProductModel
import np.sairwv.domain.repositories.ProductsRepository

class GetProductDetailsUseCase(
    private val repository: ProductsRepository
) {
    suspend operator fun invoke(id: Int): ProductModel {
        return repository.getProductById(id = id)
    }
}