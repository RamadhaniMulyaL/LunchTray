// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    // Plugin Android Application (untuk modul :app)
    alias(libs.plugins.android.application) apply false

    // Plugin Kotlin Android (jika diperlukan)
    alias(libs.plugins.kotlin.android) apply false

    // Plugin Kotlin Compose (Ini yang paling penting!)
    // CATATAN: Pastikan nama alias ini (kotlin.compose) sesuai dengan yang ada di libs.versions.toml
    alias(libs.plugins.kotlin.compose) apply false
}