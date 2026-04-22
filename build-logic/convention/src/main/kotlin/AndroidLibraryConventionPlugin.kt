package com.sree.explore.buildlogic

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.kotlin

class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            // Apply the actual Android Library plugin
            pluginManager.apply("com.android.library")

            // Configure the Android blocks for ALL library modules
            // Use withPlugin to ensure the extension is registered before we try to configure it
            pluginManager.withPlugin("com.android.library") {
                extensions.configure<LibraryExtension> {
                    configureAndroidBaseOptions(this)
                }
            }
        }
    }

    private fun Project.configureAndroidBaseOptions(extension: LibraryExtension) {
        extension.apply {
            compileSdk = 35 // Modern 2026 standard

            defaultConfig {
                minSdk = 26
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                consumerProguardFiles("consumer-rules.pro")
            }

            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_17
                targetCompatibility = JavaVersion.VERSION_17
            }

            // Standard build types for a starter kit
            buildTypes {
                release {
                    isMinifyEnabled = false
                    proguardFiles(
                        getDefaultProguardFile("proguard-android-optimize.txt"),
                        "proguard-rules.pro"
                    )
                }
            }
        }
    }
}