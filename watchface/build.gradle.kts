plugins {
    id("com.android.application")
}

android {
    namespace = "com.watchfaces.circuitboard"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.watchfaces.circuitboard"
        minSdk = 34
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0"
    }

    buildTypes {
        debug {
            isMinifyEnabled = true
            isShrinkResources = false
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = false
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}
