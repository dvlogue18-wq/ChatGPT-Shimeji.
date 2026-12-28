plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.dvlogue18.shimeji"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.dvlogue18.shimeji"
        minSdk = 23
        targetSdk = 28
        versionCode = 1
        versionName = "0.1"
    }
}
