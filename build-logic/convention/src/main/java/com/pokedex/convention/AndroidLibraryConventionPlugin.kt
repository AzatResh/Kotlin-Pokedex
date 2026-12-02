package com.pokedex.convention

import com.android.build.api.dsl.LibraryExtension
import com.pokedex.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidLibraryConventionPlugin : Plugin<Project> {

    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.android.library")

        extensions.configure<LibraryExtension> {
            compileSdk {
                version = release(
                    libs.findVersion("androidCompileSdk")
                        .get()
                        .toString()
                        .toInt()
                ) {
//                    minorApiLevel = libs.findVersion("android-compile-sdk-minor")
//                        .get()
//                        .toString()
//                        .toInt()
                }
            }

            defaultConfig {
                minSdk = libs.findVersion("androidMinSdk")
                    .get()
                    .toString()
                    .toInt()
            }
        }
    }
}