plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.hilt.gradle.plugin)
    alias(libs.plugins.ksp.gradle)
}

android {
    namespace = "com.arjuntu90.domain"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        minSdk = 28

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    testImplementation(libs.junit)

    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)

    implementation(project(":core:model"))
    implementation(project(":core:data"))
}