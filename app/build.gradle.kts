plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
    alias(libs.plugins.dagger)
}

android {
    namespace = "com.fastjetservice.myonlineshop"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.fastjetservice.myonlineshop"
        minSdk = 29
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
        }
    }

    buildFeatures {
        compose = true
    }
}

dependencies {

    // Core & Lifecycle
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.lifecycle.viewmodel.compose) // For ViewModel with Compose

    // Compose UI
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.foundation) // Foundation often used with UI
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.material.icons.core)
    implementation(libs.androidx.material.icons.extended)
    implementation(libs.androidx.compose.ui.tooling.preview) // For @Preview annotations
    implementation(libs.lottie) // Lottie for animations

    // Navigation
    implementation(libs.navigation.compose) // Jetpack Navigation for Compose

    // Networking
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging.interceptor) // Added logging interceptor
    implementation(libs.gson)

    // Coroutines
    implementation(libs.coroutines.core)
    implementation(libs.coroutines.android)

    // Dependency Injection - Hilt
    implementation(libs.hilt.android)
    implementation(libs.hilt.navigation.compose) // Hilt integration for Jetpack Navigation
    ksp(libs.hilt.android.compiler)

    // Data Persistence
    implementation(libs.datastore.preferences) // Jetpack DataStore Preferences
    implementation(libs.room.ktx) // Room Kotlin Extensions
    ksp(libs.room.compiler)       // Room Annotation Processor (changed from implementation to ksp)

    // Coil for image loading
    implementation(libs.coil.kt)

    // Unit Testing
    testImplementation(libs.junit)

    // Android Instrumented Testing
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom)) // Compose BOM for testing
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)    // Compose UI testing

    // Debugging
    debugImplementation(libs.androidx.compose.ui.tooling) // Compose tooling for debug builds
    debugImplementation(libs.androidx.compose.ui.test.manifest) // For UI tests


}