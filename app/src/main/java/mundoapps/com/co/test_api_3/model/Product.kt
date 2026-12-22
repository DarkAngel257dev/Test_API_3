package mundoapps.com.co.test_api_3.model

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.DELETE
import retrofit2.http.Path

data class Product(
    val id: Int = 0,
    val title: String,
    val price: Double,
    val category: String = "general",
    val isDeleted: Boolean = false
)

data class CreateProductRequest(
    val title: String,
    val price: Double
)

data class ProductResponse(
    val products: List<Product>
)


interface ProductsApi {
    @GET("products")
    suspend fun getProducts(): ProductResponse

    @POST("products/add")
    suspend fun createProduct(@Body request: CreateProductRequest): Product

    @DELETE("products/{id}")
    suspend fun deleteProduct(@Path("id") id: Int): Response<Product>
}