plugins {
    id("com.android.application")
}

val keystorePropertiesFile = rootProject.file("keystore.properties")
val keystoreProperties = mutableMapOf<String, String>().apply {
    if (keystorePropertiesFile.exists()) {
        keystorePropertiesFile.readLines().forEach { line ->
            val trimmed = line.trim()
            if (trimmed.isNotEmpty() && !trimmed.startsWith("#")) {
                val separator = trimmed.indexOf("=")
                if (separator > 0) {
                    put(trimmed.substring(0, separator).trim(), trimmed.substring(separator + 1))
                }
            }
        }
    }
}

fun signingProperty(name: String, fallback: String = ""): String =
    keystoreProperties[name] ?: fallback

gradle.taskGraph.whenReady {
    if (allTasks.any { it.name.contains("Release") } && !keystorePropertiesFile.exists()) {
        throw GradleException(
            "Release signing requires ${keystorePropertiesFile.path}. " +
                "Copy keystore.properties.example to keystore.properties and fill in your keystore passwords."
        )
    }
}

android {
    namespace = "com.watchfaces.circuitboard"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.watchfaces.circuitboard"
        minSdk = 34
        targetSdk = 36
        versionCode = 8
        versionName = "1.0.0"
    }

    signingConfigs {
        create("releaseUpload") {
            storeFile = rootProject.file(signingProperty("storeFile", "release/upload-keystore.jks"))
            storePassword = signingProperty("storePassword")
            keyAlias = signingProperty("keyAlias", "upload")
            keyPassword = signingProperty("keyPassword")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = signingConfigs.getByName("releaseUpload")
        }
    }

    lint {
        lintConfig = file("lint.xml")
    }
}
