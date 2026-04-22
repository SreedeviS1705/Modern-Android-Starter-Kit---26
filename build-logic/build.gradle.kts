plugins {
    `kotlin-dsl`
}

group = "com.sree.explore.buildlogic"

// This forces Gradle to realize that the code is in src/main/kotlin
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

sourceSets {
    getByName("main") {
        java.srcDir("convention/src/main/kotlin")
    }
}

dependencies {
    // Use implementation instead of compileOnly to ensure visibility during plugin compilation
    implementation(libs.android.gradlePlugin)
    implementation(libs.kotlin.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidLibrary") {
            id = "starter.android.library"
            implementationClass = "com.sree.explore.buildlogic.AndroidLibraryConventionPlugin"
        }
    }
}