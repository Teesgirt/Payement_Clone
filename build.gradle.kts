plugins {

    alias(libs.plugins.android.application) apply false

    alias(libs.plugins.android.kotlin.multiplatform.library) apply false

    alias(libs.plugins.kotlin.android) apply false

    alias(libs.plugins.kotlin.compose) apply false

    alias(libs.plugins.ksp) apply false

    alias(libs.plugins.hilt) apply false

    id("org.jetbrains.kotlin.plugin.serialization") version "2.2.10" apply false

    id("com.google.gms.google-services") version "4.4.4" apply false

    id("org.jetbrains.kotlin.multiplatform") version "2.1.10" apply false
}