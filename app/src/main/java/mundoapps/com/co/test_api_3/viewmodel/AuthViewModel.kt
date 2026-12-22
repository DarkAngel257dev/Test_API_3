package mundoapps.com.co.test_api_3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mundoapps.com.co.test_api_3.model.AuthApi
import mundoapps.com.co.test_api_3.model.LoginRequest
import mundoapps.com.co.test_api_3.model.TokenManager
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory

sealed interface LoginState {
    data object Idle : LoginState
    data object Loading : LoginState
    data object Success : LoginState
    data class Error(val message: String) : LoginState
}

class AuthViewModel(
    private val authApi: AuthApi,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            runCatching { authApi.login(LoginRequest(username.trim(), password)) }
                .onSuccess { response ->
                    tokenManager.saveToken(response.accessToken)
                    _loginState.value = LoginState.Success
                }
                .onFailure { e ->
                    _loginState.value = LoginState.Error(e.message ?: "Credenciales inválidas")
                }
        }
    }

    fun logout() {
        viewModelScope.launch {
            tokenManager.clearToken()
            _loginState.value = LoginState.Idle
        }
    }

    companion object {
        fun factory(authApi: AuthApi, tokenManager: TokenManager): ViewModelProvider.Factory =
            viewModelFactory {
                initializer { AuthViewModel(authApi, tokenManager) }
            }
    }
}