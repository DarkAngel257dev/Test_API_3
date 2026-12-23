package mundoapps.com.co.test_api_3.model

import retrofit2.http.Body
import retrofit2.http.POST

data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginResponse(
    val accessToken: String,
    val refreshToken: String
)

interface AuthApi {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
}

class AuthException : Exception("Sesión expirada. Inicia sesión de nuevo.")



//    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.0")
//    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.0")
//    implementation("com.squareup.retrofit2:retrofit:2.11.0")
//    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
//    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
//    implementation(libs.androidx.navigation.compose)
//    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
//    // DataStore (preferencias)
//    implementation("androidx.datastore:datastore-preferences:1.1.1")
//
//    // Iconos extendidos (Warning, Refresh, Delete, Edit, etc.)
//    implementation("androidx.compose.material:material-icons-extended:1.6.8")
//
//android {
//    namespace = "mundoapps.com.co.test_api_3"
//    compileSdk {
//        version = release(37){
//            minorApiLevel = 2
//        }
//    }