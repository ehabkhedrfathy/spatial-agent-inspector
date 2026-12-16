plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.ehabkhedr.spatialinspector"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ehabkhedr.spatialinspector"
        minSdk = 32
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    // Add the PICO Spatial SDK dependency via the PICO Spatial Plugin / PICO CLI
    // when opening this project in Android Studio on a PICO OS 6 workstation.
}
