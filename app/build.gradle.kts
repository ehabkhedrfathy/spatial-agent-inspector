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
        versionName = "0.2.0"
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

    // Official PICO Spatial SDK (PICO OS 6, v6.3.4)
    implementation(platform(libs.pico.spatial.bom))
    implementation(libs.pico.spatial.core)
    implementation(libs.pico.spatial.ui.platform)
    implementation(libs.pico.spatial.ui.foundation)
    implementation(libs.pico.spatial.ui.design)
}
