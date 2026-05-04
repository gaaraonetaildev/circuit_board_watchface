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
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    lint {
        lintConfig = file("lint.xml")
    }
}
