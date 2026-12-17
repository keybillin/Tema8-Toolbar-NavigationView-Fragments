// Archivo raíz: declara el plugin de Android que usa el módulo app.
// El classpath fija el compilador de Kotlin en 2.4.21: las bibliotecas
// AndroidX actuales vienen compiladas con Kotlin 2.4 y el que trae AGP es más viejo.
buildscript {
    dependencies {
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.21")
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
}
