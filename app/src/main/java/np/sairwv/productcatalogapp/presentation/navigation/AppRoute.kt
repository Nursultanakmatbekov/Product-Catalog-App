package np.sairwv.productcatalogapp.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute {

    @Serializable
    object ProductsList : AppRoute

    @Serializable
    data class ProductDetails(val productId: Int) : AppRoute

    @Serializable
    data class Compare(val id1: Int, val id2: Int)
}