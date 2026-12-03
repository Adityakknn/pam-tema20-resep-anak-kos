import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.sqldelight)
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }
    
    android {
       namespace = "com.example.pam_tema20_resep_anak_kos.shared"
       compileSdk = libs.versions.android.compileSdk.get().toInt()
       minSdk = libs.versions.android.minSdk.get().toInt()
    
       compilerOptions {
           jvmTarget = JvmTarget.JVM_11
       }
       androidResources {
           enable = true
       }
       withHostTest {
           isIncludeAndroidResources = true
       }
       withDeviceTestBuilder {
           sourceSetTreeName = "test"
       }.configure {
           instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
       }
    }
    
    sourceSets {
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.compose.uiTooling)
            implementation(libs.sqldelight.android.driver)
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.navigation.compose)
            implementation(libs.compose.material.icons.extended)
            implementation(libs.ktor.client.core) // TODO: TAMBAHAN REST API
            implementation(libs.ktor.client.cio) // TODO: TAMBAHAN REST API
            implementation(libs.ktor.client.content.negotiation) // TODO: TAMBAHAN REST API
            implementation(libs.ktor.serialization.kotlinx.json) // TODO: TAMBAHAN REST API
            implementation(libs.sqldelight.coroutines.extensions)
            implementation(libs.koin.core) // TODO: TAMBAHAN KOIN & TEST
            implementation(libs.koin.compose.viewmodel) // TODO: TAMBAHAN KOIN & TEST
        }
        iosMain.dependencies {
            implementation(libs.sqldelight.native.driver)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.koin.test) // TODO: TAMBAHAN KOIN & TEST
            implementation(libs.kotlinx.coroutines.test) // TODO: TAMBAHAN KOIN & TEST
            implementation(libs.compose.ui.test) // TODO: TAMBAHAN KOIN & TEST
        }
    }
}

sqldelight {
    databases {
        create("ResepDb") {
            packageName.set("com.example.pam_tema20_resep_anak_kos.db")
        }
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)
}
