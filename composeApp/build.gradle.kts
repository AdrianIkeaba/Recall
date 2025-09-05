import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.Properties

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeHotReload)
    kotlin("plugin.serialization") version "2.1.20"
    alias(libs.plugins.googleGmsGoogleServices)
    alias(libs.plugins.googleFirebaseCrashlytics)
    id("com.google.devtools.ksp")
    id("androidx.room")
    id("com.codingfeline.buildkonfig")
//    alias(libs.plugins.buildKonfig)
}

room {
    schemaDirectory("$projectDir/schemas")
}

buildkonfig {
    packageName = "com.ghostdev.recall"

    // Read from local.properties
    val localPropertiesFile = rootProject.file("local.properties")
    val localProperties = Properties()
    if (localPropertiesFile.exists()) {
        localProperties.load(localPropertiesFile.inputStream())
    }

    defaultConfigs {
        buildConfigField(
            type = com.codingfeline.buildkonfig.compiler.FieldSpec.Type.STRING,
            name = "SUPABASE_URL",
            value = "\"${localProperties.getProperty("SUPABASE_URL", "")}\""
        )
        buildConfigField(
            type = com.codingfeline.buildkonfig.compiler.FieldSpec.Type.STRING,
            name = "SUPABASE_KEY",
            value = "\"${localProperties.getProperty("SUPABASE_KEY", "")}\""
        )
    }
}

kotlin {
    androidTarget {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true

            // Disable accessibility features temporarily
            freeCompilerArgs += listOf(
                "-Xoverride-konan-properties=osFamily=ios",
                "-Xdisable-phases=EscapeAnalysis"
            )
        }
    }

    sourceSets {
        androidMain.dependencies {
            // --- Android-specific ---
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)

            // --- Networking (Ktor - Android) ---
            implementation(libs.ktor.client.okhttp)

            // --- Dependency Injection (Koin - Android) ---
            implementation(libs.koin.android)
            implementation(libs.koin.androidx.compose)

            // -- AndroidX Startup ---
            implementation(libs.androidx.startup.runtime)
        }

        iosMain.dependencies {
            // --- Networking (Ktor - iOS) ---
            implementation(libs.ktor.client.darwin)
        }

        commonMain.dependencies {
            // --- Jetpack Compose Multiplatform ---
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)

            // --- Lifecycle & State Management ---
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.navigation.compose)

            // --- Serialization & Date/Time ---
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.kotlinx.datetime)

            // --- Dependency Injection (Koin - Common) ---
            implementation(libs.koin.core)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.koin.compose)
            implementation("io.insert-koin:koin-androidx-compose-navigation:4.0.4")

            // --- Local Storage ---
            implementation(libs.room.runtime)
            implementation(libs.sqlite.bundled)
            implementation(libs.androidx.datastore)
            implementation(libs.androidx.datastore.preferences)
            implementation(libs.multiplatform.settings)
            implementation(libs.multiplatform.settings.no.arg)

            // --- Networking (Ktor - Common) ---
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.logging)

            // --- Image Loading ---
            implementation(libs.coil.compose)
            implementation(libs.coil.network.ktor)

            // --- Revenue Cat ---
            implementation(libs.purchases.core)
            implementation(libs.purchases.datetime)
            implementation(libs.purchases.either)
            implementation(libs.purchases.result)

            implementation(libs.supabase.postgrest)
            implementation(libs.supabase.auth)
            implementation(libs.supabase.storage)
            implementation(libs.supabase.realtime)
            implementation(libs.supabase.functions)
            implementation(libs.supabase.gotrue)
            implementation(libs.play.services.auth)


            // --- Haze (Glass morphism) ---
            implementation(libs.haze)

            // logging
            implementation("io.github.aakira:napier:2.7.0")


        }

        commonTest.dependencies {
            // --- Testing ---
            implementation(libs.kotlin.test)
        }

        named { it.lowercase().startsWith("ios") }.configureEach {
            languageSettings {
                optIn("kotlinx.cinterop.ExperimentalForeignApi")
            }
        }
    }
}
android {
    namespace = "com.ghostdev.recall"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.ghostdev.recall"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
        }
        firebaseCrashlytics {
            // Send reports for debug builds
            mappingFileUploadEnabled = true
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    add("kspAndroid", libs.room.compiler)
    add("kspIosSimulatorArm64", libs.room.compiler)
    add("kspIosX64", libs.room.compiler)
    add("kspIosArm64", libs.room.compiler)
    implementation(libs.firebase.analytics)
    implementation(libs.firebase.crashlytics)
    debugImplementation(compose.uiTooling)
    implementation(libs.kotlinx.coroutines.core)
}