package mundoapps.com.co.test_api_3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import mundoapps.com.co.test_api_3.model.TokenManager
import mundoapps.com.co.test_api_3.network.NetworkModule
import mundoapps.com.co.test_api_3.repository.ProductsRepository
import mundoapps.com.co.test_api_3.ui.theme.Test_API_3Theme
import mundoapps.com.co.test_api_3.viewmodel.AuthViewModel
import mundoapps.com.co.test_api_3.viewmodel.ProductsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        val tokenManager = TokenManager(applicationContext)
        val authApi = NetworkModule.provideAuthApi()
        val productsApi = NetworkModule.provideProductsApi(tokenManager)
        val productsRepository = ProductsRepository(productsApi, tokenManager)


        setContent {
            Test_API_3Theme() {

                val authViewModel: AuthViewModel = viewModel(
                    factory = AuthViewModel.factory(authApi, tokenManager)
                )
                val productsViewModel: ProductsViewModel = viewModel(
                    factory = ProductsViewModel.factory(productsRepository, tokenManager)
                )

                AppRoot(
                    authViewModel = authViewModel,
                    productsViewModel = productsViewModel,
                    tokenManager = tokenManager)

            }

        }
    }
}

