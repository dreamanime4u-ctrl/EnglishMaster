plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

val admobAppId = providers.gradleProperty("ADMOB_APP_ID").orElse("").get()
val admobBannerAdUnitId = providers.gradleProperty("ADMOB_BANNER_AD_UNIT_ID").orElse("").get()
val releaseAdsConfigured = admobAppId.isNotBlank() && admobBannerAdUnitId.isNotBlank()

android {
    namespace = "com.englishmaster.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.englishmaster.app"
        minSdk = 23
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        manifestPlaceholders["ADMOB_APP_ID"] = ""
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        debug {
            buildConfigField("boolean", "ADS_ENABLED", "true")
            buildConfigField(
                "String",
                "BANNER_AD_UNIT_ID",
                "\"ca-app-pub-3940256099942544/6300978111\""
            )
            manifestPlaceholders["ADMOB_APP_ID"] =
                "ca-app-pub-3940256099942544~3347511713"
        }

        release {
            isMinifyEnabled = false
            buildConfigField(
                "boolean",
                "ADS_ENABLED",
                releaseAdsConfigured.toString()
            )
            buildConfigField(
                "String",
                "BANNER_AD_UNIT_ID",
                "\"$admobBannerAdUnitId\""
            )
            manifestPlaceholders["ADMOB_APP_ID"] = admobAppId
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("com.google.android.gms:play-services-ads:24.7.0")
}
