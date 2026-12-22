package mundoapps.com.co.test_api_3

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.flow.map
import mundoapps.com.co.test_api_3.model.TokenManager
import mundoapps.com.co.test_api_3.screen.LoginScreen
import mundoapps.com.co.test_api_3.screen.ProductsScreen
import mundoapps.com.co.test_api_3.util.CenteredLoader
import mundoapps.com.co.test_api_3.viewmodel.AuthViewModel
import mundoapps.com.co.test_api_3.viewmodel.ProductsViewModel


sealed interface SessionState {
    data object Loading : SessionState
    data object LoggedOut : SessionState
    data object LoggedIn : SessionState
}

@SuppressLint("FlowOperatorInvokedInComposition")
@Composable
fun AppRoot(
    authViewModel: AuthViewModel,
    productsViewModel: ProductsViewModel,
    tokenManager: TokenManager
) {
    val sessionState by tokenManager.tokenFlow
        .map { token ->
            if (token.isNullOrBlank()) SessionState.LoggedOut
            else SessionState.LoggedIn
        }
        .collectAsStateWithLifecycle(initialValue = SessionState.Loading)

    when (sessionState) {
        SessionState.Loading -> CenteredLoader()
        SessionState.LoggedOut -> LoginScreen(authViewModel)
        SessionState.LoggedIn -> ProductsScreen(
            viewModel = productsViewModel,
            onLogout = { authViewModel.logout() }
        )
    }
}