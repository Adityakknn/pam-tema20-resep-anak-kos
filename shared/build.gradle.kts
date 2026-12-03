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

    // TODO: TAMBAHAN KOIN & TEST
    jvm("desktop")
    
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
            implementation(libs.androidx.activity.compose)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.compose.uiTooling)
            implementation(libs.sqldelight.android.driver)
            implementation(libs.ktor.client.cio)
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
            implementation(libs.compose.material.icons.extended) // TODO: TAMBAHAN KOIN & TEST
            implementation(libs.ktor.client.core) // TODO: TAMBAHAN REST API
            implementation(libs.ktor.client.content.negotiation) // TODO: TAMBAHAN REST API
            implementation(libs.ktor.serialization.kotlinx.json) // TODO: TAMBAHAN REST API
            implementation(libs.sqldelight.coroutines.extensions)
            // TODO: TAMBAHAN KOIN & TEST
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
        }
        iosMain.dependencies {
            implementation(libs.sqldelight.native.driver)
            implementation(libs.ktor.client.darwin)
        }
        // TODO: TAMBAHAN KOIN & TEST
        val desktopMain by getting {
            dependencies {
                implementation(compose.desktop.currentOs)
                implementation(libs.sqldelight.sqlite.driver)
                implementation(libs.ktor.client.cio) // TODO: TAMBAHAN KOIN & TEST
            }
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            // TODO: TAMBAHAN KOIN & TEST
            implementation(libs.koin.test)
            implementation(libs.kotlinx.coroutines.test)
        }
        // TODO: TAMBAHAN KOIN & TEST
        val desktopTest by getting {
            dependencies {
                implementation(compose.desktop.currentOs)
                implementation(libs.compose.ui.test)
            }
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

// TODO: TAMBAHAN KOIN & TEST
tasks.withType<org.gradle.api.tasks.testing.Test>().configureEach {
    val desktopTestHome = layout.buildDirectory.dir("desktop-test-home").get().asFile
    desktopTestHome.mkdirs()
    systemProperty("user.home", desktopTestHome.absolutePath)
}
