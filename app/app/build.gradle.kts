plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.vincent.v2ray"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.vincent.v2ray"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
