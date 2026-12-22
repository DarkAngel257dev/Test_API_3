package mundoapps.com.co.test_api_3.network

import mundoapps.com.co.test_api_3.model.AuthApi
import mundoapps.com.co.test_api_3.model.AuthInterceptor
import mundoapps.com.co.test_api_3.model.ProductsApi
import mundoapps.com.co.test_api_3.model.TokenManager
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object NetworkModule {
    private const val BASE_URL = "https://dummyjson.com/"

    private fun loggingInterceptor() = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    fun provideAuthApi(): AuthApi {
        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor())
            .build()
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AuthApi::class.java)
    }

    fun provideProductsApi(tokenManager: TokenManager): ProductsApi {
        val client = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(tokenManager))
            .addInterceptor(loggingInterceptor())
            .build()
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProductsApi::class.java)
    }
}