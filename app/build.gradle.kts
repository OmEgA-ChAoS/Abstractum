plugins {
    id("com.android.application")
}

android {
    namespace = "dev.abstractum.iconpack"
    compileSdk = 36

    defaultConfig {
        applicationId = "dev.abstractum.iconpack"
        minSdk = 21
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
        multiDexEnabled = true
    }

    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    val releaseStoreFile: String? = System.getenv("RELEASE_STORE_FILE")
    signingConfigs {
        create("release") {
            if (releaseStoreFile != null) {
                storeFile = file(releaseStoreFile)
                storePassword = System.getenv("RELEASE_STORE_PASSWORD")
                keyAlias = System.getenv("RELEASE_KEY_ALIAS")
                keyPassword = System.getenv("RELEASE_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isDebuggable = false
            isMinifyEnabled = true
            signingConfig = if (releaseStoreFile != null) {
                signingConfigs.getByName("release")
            } else {
                signingConfigs.getByName("debug")
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    bundle {
        language {
            enableSplit = false
        }
    }
}

dependencies {
    implementation("com.github.Donnnno:candybar-foss:3.23.0")
}

val copyIcons = tasks.register<Copy>("copyIcons") {
    from("${rootProject.projectDir}/icons/dark")
    into("$projectDir/src/main/res/drawable-nodpi")
    include("*.png")
}

val copyXMLs = tasks.register<Copy>("copyXMLs") {
    from("$projectDir/src/main/res/xml") {
        include("appfilter.xml", "drawable.xml")
    }
    into("$projectDir/src/main/assets/")
}

tasks.configureEach {
    if (name == "preBuild") {
        dependsOn(copyIcons, copyXMLs)
    }
}
