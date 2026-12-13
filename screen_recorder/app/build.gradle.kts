import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Upload-key credentials: keystore.properties (git-ignored) or environment variables (CI).
val keystoreProps = Properties().apply {
    val f = rootProject.file("keystore.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}
fun secret(key: String, env: String): String? = keystoreProps.getProperty(key) ?: System.getenv(env)

android {
    namespace = "com.apkk.screenrec"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.apkk.screenrec"
        minSdk = 29
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
    }

    signingConfigs {
        create("upload") {
            val path = secret("storeFile", "UPLOAD_STORE_FILE")
            if (path != null) {
                storeFile = rootProject.file(path)
                storePassword = secret("storePassword", "UPLOAD_STORE_PASSWORD")
                keyAlias = secret("keyAlias", "UPLOAD_KEY_ALIAS")
                keyPassword = secret("keyPassword", "UPLOAD_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            // Signed with the upload key when available; otherwise falls back to debug key (local testing only).
            signingConfig = if (secret("storeFile", "UPLOAD_STORE_FILE") != null)
                signingConfigs.getByName("upload") else signingConfigs.getByName("debug")
        }
    }
    bundle {
        language { enableSplit = false }
    }
    lint {
        abortOnError = true
        checkReleaseBuilds = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
