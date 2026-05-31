package np.sairwv.productcatalogapp.di

import np.sairwv.data.network.repositories.ProductsRepositoryImpl
import np.sairwv.domain.repositories.ProductsRepository
import np.sairwv.domain.usecase.GetProductDetailsUseCase
import np.sairwv.domain.usecase.GetProductsUseCase
import np.sairwv.productcatalogapp.presentation.productcompare.CompareMiddleware
import np.sairwv.productcatalogapp.presentation.productcompare.CompareReducer
import np.sairwv.productcatalogapp.presentation.productcompare.viewmodel.CompareViewModel
import np.sairwv.productcatalogapp.presentation.productdetails.ProductDetailsMiddleware
import np.sairwv.productcatalogapp.presentation.productdetails.ProductDetailsReducer
import np.sairwv.productcatalogapp.presentation.productdetails.viewmodel.ProductDetailsViewModel
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListMiddleware
import np.sairwv.productcatalogapp.presentation.productslist.ProductsListReducer
import np.sairwv.productcatalogapp.presentation.productslist.viewmodel.ProductsListViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

class AppModule {

    val module = module {

        single<ProductsRepository> { ProductsRepositoryImpl(productsApiService = get()) }

        factory { GetProductsUseCase(repository = get()) }
        factory { GetProductDetailsUseCase(repository = get()) }

        factory { ProductsListMiddleware(getProductsUseCase = get()) }
        factory { ProductsListReducer() }
        viewModel { ProductsListViewModel(middleware = get(), reducer = get()) }

        factory { ProductDetailsMiddleware(getProductDetailsUseCase = get()) }
        factory { ProductDetailsReducer() }
        viewModel { ProductDetailsViewModel(middleware = get(), reducer = get()) }

        factory { CompareMiddleware(getProductUseCase = get()) }
        factory { CompareReducer() }
        viewModel { (id1: Int, id2: Int) ->
            CompareViewModel(
                middleware = get(),
                reducer = get()
            )
        }
    }
}