package np.sairwv.data.network.repositories

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import np.sairwv.data.network.remote.apiservice.ProductsApiService
import np.sairwv.data.network.remote.dtos.toDomain
import np.sairwv.domain.model.ProductModel
import np.sairwv.domain.model.ProductsPageModel
import np.sairwv.domain.repositories.ProductsRepository

class ProductsRepositoryImpl(
    private val productsApiService: ProductsApiService
) : ProductsRepository {

    private val pageLimit = 10

    override suspend fun getProducts(page: Int): ProductsPageModel =
        withContext(Dispatchers.IO) {
            val currentSkip = (page - 1) * pageLimit

            val response = productsApiService.getProducts(limit = pageLimit + 1, skip = currentSkip)

            val hasNextPage = response.products.size > pageLimit

            val domainProducts = if (hasNextPage) {
                response.products.dropLast(1).map { it.toDomain() }
            } else {
                response.products.map { it.toDomain() }
            }

            ProductsPageModel(
                products = domainProducts,
                isNextAvailable = hasNextPage
            )
        }

    override suspend fun getProductById(id: Int): ProductModel =
        withContext(Dispatchers.IO) {
            val dto = productsApiService.getProductById(id = id)
            dto.toDomain()
        }
}