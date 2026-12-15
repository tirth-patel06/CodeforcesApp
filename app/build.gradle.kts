plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Passed in by the GitHub workflow (-PbuildNumber=... -PgithubRepo=owner/repo).
val buildNumber: Int = (project.findProperty("buildNumber") as String?)?.toIntOrNull() ?: 0
val githubRepo: String = (project.findProperty("githubRepo") as String?) ?: ""

android {
    namespace = "com.example.codeforces"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.codeforces"
        minSdk = 24
        targetSdk = 34
        versionCode = 100 + buildNumber
        versionName = "1.0.$buildNumber"
        buildConfigField("int", "BUILD_NUMBER", "$buildNumber")
        buildConfigField("String", "GITHUB_REPO", "\"$githubRepo\"")
    }

    buildFeatures {
        buildConfig = true
    }

    // Same key on every build, so Android accepts a new build as an update.
    // Default: the demo key in keystore/. Recommended for a public project:
    // provide your own PRIVATE key through environment variables (see docs/SIGNING.md).
    signingConfigs {
        getByName("debug") {
            val envPath = System.getenv("KEYSTORE_PATH")
            val repoKey = rootProject.file("keystore/codeforces.keystore")
            val ks = if (!envPath.isNullOrEmpty()) file(envPath) else repoKey
            if (ks.exists()) {
                storeFile = ks
                storePassword = System.getenv("KEYSTORE_PASSWORD")?.takeIf { it.isNotEmpty() } ?: "android"
                keyAlias = System.getenv("KEY_ALIAS")?.takeIf { it.isNotEmpty() } ?: "codeforces"
                keyPassword = System.getenv("KEY_PASSWORD")?.takeIf { it.isNotEmpty() } ?: "android"
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")
    implementation("androidx.work:work-runtime-ktx:2.12.0")
}
