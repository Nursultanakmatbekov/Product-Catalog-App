package np.sairwv.data.network.remote.apiservice

import np.sairwv.data.network.remote.dtos.ProductDto
import np.sairwv.data.network.remote.dtos.ProductsListResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ProductsApiService {

    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int = 10,
        @Query("skip") skip: Int = 0
    ): ProductsListResponse

    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") id: Int
    ): ProductDto
}