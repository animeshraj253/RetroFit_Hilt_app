plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
//    id ("kotlin-kapt") // Apply the kapt plugin
//    id("com.google.devtools.ksp")
//    id ("dagger.hilt.android.plugin") // Apply the Hilt plugin
    id("com.google.devtools.ksp")
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.example.retrofitwiithdi"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.retrofitwiithdi"
        minSdk = 24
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
    buildFeatures{
        viewBinding = true
        dataBinding = true
    }
}
kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
    }
}


dependencies {

    // hilt
//    implementation("com.google.dagger:hilt-android:2.50") // Use the same version as the plugin
//    kapt("com.google.dagger:hilt-android-compiler:2.50") // Use 'kap
//
//    implementation("com.google.dagger:hilt-android-gradle-plugin:2.50")
//    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.3.9")

    implementation("com.google.dagger:hilt-android:2.57.1")
    ksp("com.google.dagger:hilt-android-compiler:2.57.1")


    // Retrofit core
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    // Converter (e.g., Gson)
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    // Optional: OkHttp logging interceptor
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.3.9")

    val lifecycle_version = "2.10.0"
    val arch_version = "2.2.0"

    // ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:$lifecycle_version")
    // LiveData
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:${lifecycle_version}")
    // Annotation processor
    implementation("com.squareup.okhttp3:logging-interceptor:5.3.0")


    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
