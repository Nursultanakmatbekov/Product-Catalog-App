package np.sairwv.domain.repositories

import np.sairwv.domain.model.ProductModel
import np.sairwv.domain.model.ProductsPageModel

interface ProductsRepository {

    suspend fun getProducts(page: Int): ProductsPageModel
    suspend fun getProductById(id: Int): ProductModel
}