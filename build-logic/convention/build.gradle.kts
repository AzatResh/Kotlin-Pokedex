plugins {
    `kotlin-dsl`
}

dependencies {
    compileOnly(libs.gradle.plugin.android)
}

gradlePlugin {
    plugins {
        register("androidLibrary") {
            id = "com.pokedex.android.library"
            implementationClass = "com.pokedex.convention.AndroidLibraryConventionPlugin"
        }
    }
}

