plugins {
    alias(libs.plugins.pokedex.android.library)
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.pokedex.data"
}

dependencies {
    implementation(project(":core:domain"))

    // Сетевые запросы и преобразование JSON
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation(libs.gson)

    implementation(libs.kotlinx.coroutines.core)

    // Hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)

    // @Inject и @Singleton
    implementation(libs.javax.inject)
}