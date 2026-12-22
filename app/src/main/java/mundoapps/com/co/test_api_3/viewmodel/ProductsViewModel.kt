package mundoapps.com.co.test_api_3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mundoapps.com.co.test_api_3.model.Product
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import mundoapps.com.co.test_api_3.model.TokenManager
import mundoapps.com.co.test_api_3.repository.ProductsRepository

sealed interface ProductsListState {
    data object Loading : ProductsListState
    data class Success(val products: List<Product>) : ProductsListState
    data class Error(val message: String) : ProductsListState
}

data class ProductsUiState(
    val listState: ProductsListState = ProductsListState.Loading,
    val isSubmitting: Boolean = false,
    val deletingId: Int? = null
)

class ProductsViewModel(
    private val repository: ProductsRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductsUiState())
    val uiState: StateFlow<ProductsUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<String>()
    val events: SharedFlow<String> = _events.asSharedFlow()

    init {
        viewModelScope.launch {
            tokenManager.tokenFlow.collect { token ->
                if (token.isNullOrBlank()) {
                    _uiState.value = ProductsUiState()
                } else {
                    loadProducts()
                }
            }
        }
    }

    fun loadProducts() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(listState = ProductsListState.Loading)
            repository.getProducts()
                .onSuccess { products ->
                    _uiState.value = _uiState.value.copy(
                        listState = ProductsListState.Success(products)
                    )
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(
                        listState = ProductsListState.Error(e.message ?: "Error desconocido")
                    )
                }
        }
    }

    fun createProduct(title: String, price: Double) {
        if (title.isBlank() || price <= 0) return
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSubmitting = true)
            repository.createProduct(title.trim(), price)
                .onSuccess { newProduct ->
                    val current = (_uiState.value.listState as? ProductsListState.Success)
                        ?.products.orEmpty()
                    _uiState.value = _uiState.value.copy(
                        isSubmitting = false,
                        listState = ProductsListState.Success(listOf(newProduct) + current)
                    )
                    _events.emit("Producto añadido")
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(isSubmitting = false)
                    _events.emit("Error al crear: ${e.message}")
                }
        }
    }

    fun deleteProduct(id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(deletingId = id)
            repository.deleteProduct(id)
                .onSuccess {
                    val current = (_uiState.value.listState as? ProductsListState.Success)
                        ?.products.orEmpty()
                    _uiState.value = _uiState.value.copy(
                        deletingId = null,
                        listState = ProductsListState.Success(current.filterNot { it.id == id })
                    )
                    _events.emit("Producto eliminado")
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(deletingId = null)
                    _events.emit("Error al eliminar: ${e.message}")
                }
        }
    }

    companion object {
        fun factory(
            repository: ProductsRepository,
            tokenManager: TokenManager
        ): ViewModelProvider.Factory = viewModelFactory {
            initializer { ProductsViewModel(repository, tokenManager) }
        }
    }
}