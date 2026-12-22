package mundoapps.com.co.test_api_3.repository

import mundoapps.com.co.test_api_3.model.AuthException
import mundoapps.com.co.test_api_3.model.CreateProductRequest
import mundoapps.com.co.test_api_3.model.Product
import mundoapps.com.co.test_api_3.model.ProductsApi
import mundoapps.com.co.test_api_3.model.TokenManager
import retrofit2.HttpException

class ProductsRepository(
    private val api: ProductsApi,
    private val tokenManager: TokenManager
) {

    suspend fun getProducts(): Result<List<Product>> = runCatching {
        try {
            api.getProducts().products
        } catch (e: HttpException) {
            if (e.code() == 401) {
                tokenManager.clearToken()
                throw AuthException()
            }
            throw e
        }
    }

    suspend fun createProduct(title: String, price: Double): Result<Product> = runCatching {
        try {
            api.createProduct(CreateProductRequest(title, price))
        } catch (e: HttpException) {
            if (e.code() == 401) {
                tokenManager.clearToken()
                throw AuthException()
            }
            throw e
        }
    }

    suspend fun deleteProduct(id: Int): Result<Unit> = runCatching {
        try {
            val response = api.deleteProduct(id)
            if (!response.isSuccessful) error("HTTP ${response.code()}")
            Unit
        } catch (e: HttpException) {
            if (e.code() == 401) {
                tokenManager.clearToken()
                throw AuthException()
            }
            throw e
        }
    }
}