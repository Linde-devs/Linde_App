import java.io.StringReader
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

// La URL de la API se puede cambiar en local.properties (no se sube a git) con la línea:
//   linde.apiUrl=http://localhost:5080/api/
// Si no está, se usa la del emulador.
val apiUrl: String = providers.fileContents(rootProject.layout.projectDirectory.file("local.properties"))
    .asText.orNull
    ?.let { texto -> Properties().apply { load(StringReader(texto)) }.getProperty("linde.apiUrl") }
    ?: "http://10.0.2.2:5080/api/"

android {
    namespace = "josue.com.bo.linde"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "josue.com.bo.linde"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // URL base de la API en un solo lugar (ver apiUrl arriba).
        // Emulador: http://10.0.2.2:5080/api/
        // Celular por USB (con "adb reverse tcp:5080 tcp:5080"): http://localhost:5080/api/
        // Celular por Wi-Fi: http://<IP-de-la-PC>:5080/api/
        buildConfigField("String", "API_URL", "\"$apiUrl\"")
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    implementation(libs.recyclerview)
    implementation(libs.swiperefreshlayout)
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    implementation(libs.okhttp.logging)
    implementation(libs.osmdroid)
    implementation(libs.play.services.location)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}
