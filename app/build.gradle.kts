// Diapositiva 4: Empty Views Activity · Kotlin · minSdk 24 y las bibliotecas del tema 8.
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.miapp"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.miapp"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

// app/build.gradle.kts (módulo app)
dependencies {
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("com.google.android.material:material:1.14.0")
    implementation("androidx.drawerlayout:drawerlayout:1.2.0")
    implementation("androidx.navigation:navigation-fragment:2.10.2")
    implementation("androidx.navigation:navigation-ui:2.10.2")
    implementation("de.hdodenhof:circleimageview:3.1.0")
}
