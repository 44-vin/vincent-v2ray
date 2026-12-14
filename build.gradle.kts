
plugins {
    id("com.android.application") version "9.5.0"
    id("org.jetbrains.kotlin.android") version "2.4.10"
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
