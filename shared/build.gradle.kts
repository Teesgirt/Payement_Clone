plugins {

    kotlin("multiplatform")

    alias(libs.plugins.android.kotlin.multiplatform.library)
}

kotlin {

    androidLibrary {

        namespace =
            "com.payementclone.shared"

        compileSdk = 36

        minSdk = 24
    }

    iosX64()

    iosArm64()

    iosSimulatorArm64()

    targets.withType<
            org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget
            > {

        binaries {

            framework {

                baseName = "shared"

                isStatic = true
            }
        }
    }

    sourceSets {

        commonMain.dependencies {

            implementation(
                "io.ktor:ktor-client-core:2.3.7"
            )

            implementation(
                "org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3"
            )

            implementation(
                "org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.2"
            )
        }

        androidMain.dependencies {

            implementation(
                "io.ktor:ktor-client-okhttp:2.3.7"
            )
        }

        iosMain.dependencies {

            implementation(
                "io.ktor:ktor-client-darwin:2.3.7"
            )
        }
    }
}