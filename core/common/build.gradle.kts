plugins {
    id("starter.android.library")
}

android {
    namespace = "com.sree.explore.starterkit.core.common" // Update this for each module (e.g., .core.data)
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}