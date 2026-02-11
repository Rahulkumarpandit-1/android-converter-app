plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.myapplication"
    // Set both to 35 for the best stability right now
    compileSdk = 35

    defaultConfig {
         applicationId = "com.example.myapplication"
        // API 21 is the modern standard; many 1.6.x libraries require it
         minSdk = 21
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        // REQUIRED: Modern Android builds require Java 17
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.cardview)

    // Calculator library - this is the correct version for your code
    implementation("net.objecthunter:exp4j:0.4.8")

    // NOTE: Rhino-android 4.0.2 was removed as it does not exist.

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}