package np.sairwv.productcatalogapp

import android.app.Application
import np.sairwv.data.network.remote.di.NetworkModule
import np.sairwv.productcatalogapp.di.AppModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)

            modules(
                listOf(
                    NetworkModule().module,
                    AppModule().module
                )
            )
        }
    }
}