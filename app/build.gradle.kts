plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.evaluacion_semana_10"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.evaluacion_semana_10"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures {
        buildConfig = true // ← Esto activa la generación de BuildConfig
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            // SE ELIMINA: android:debuggable="true" para que se desactive en produccion.
            // corresponde con: doc(best_practices) 4. Desactivación de depuración en producción.
            /*
            Cumplimiento de la Desactivación de Depuración en Producción (Práctica #2)
            DEBUGGABLE: Es una convención clara que se alinea con el concepto de depuración
            "false": Desactiva explicitamente la funcionalidad de depuración a nivel de código.
             */
            buildConfigField("boolean", "DEBUGGABLE", "false")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation("com.google.android.gms:play-services-maps:17.0.1")
    implementation("com.google.android.gms:play-services-location:18.0.0")
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}