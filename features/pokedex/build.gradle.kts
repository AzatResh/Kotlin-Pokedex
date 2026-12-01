plugins {
    alias(libs.plugins.pokedex.android.library)
}

android {
    namespace = "com.pokedex.features.pokedex"
}
dependencies {
    implementation(project(":core:domain"))
}

