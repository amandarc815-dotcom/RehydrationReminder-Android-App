// Write by Amaanda C
plugins {
    id("com.android.application") // Set the application ID for the project
    id("kotlin-android") // Enable Kotlin Android extensions
    id("kotlin-kapt") // Enable Kotlin KAPT
}
android {
    namespace = "com.bignerdranch.android.rehydrationreminder" // Set the namespace for the project
    compileSdk = 34 // Set the compile SDK version
    defaultConfig {
        applicationId = "com.bignerdranch.android.rehydrationreminder" // Set the application ID to match the namespace
        minSdk = 24  // Set the minimum SDK version
        targetSdk = 34 // Set the target SDK version
        versionCode = 1 // Set the version code for the project
        versionName = "1.0" // Set the version name for the project
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner" // Set the test runner for the project
    }
    // Set the build tools version to match the Android version
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    // Enable view binding for the project
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    // Set the JVM target version to 11
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
    }
}

// Set the necessary dependencies for the project
dependencies {
    implementation("androidx.room:room-runtime:2.6.0")
    implementation("androidx.room:room-ktx:2.6.0")
    implementation("androidx.core:core-ktx:1.9.0")
    implementation("androidx.appcompat:appcompat:1.5.1")
    implementation("com.google.android.material:material:1.8.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.3")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.4.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.3.9")
    kapt("androidx.room:room-compiler:2.6.0")
}
