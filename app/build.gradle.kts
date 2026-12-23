plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)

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


}

android {
    namespace = "mundoapps.com.co.test_api_3"
    compileSdk {
        version = release(37){
            minorApiLevel = 2
        }
    }

    defaultConfig {
        applicationId = "mundoapps.com.co.test_api_3"
        minSdk = 29
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }

}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.foundation.layout)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)


    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.0")
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    implementation(libs.androidx.navigation.compose)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    // DataStore (preferencias)
    implementation("androidx.datastore:datastore-preferences:1.1.1")

    // Iconos extendidos (Warning, Refresh, Delete, Edit, etc.)
    implementation("androidx.compose.material:material-icons-extended:1.6.8")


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



    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}