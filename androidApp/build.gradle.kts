import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.Properties

plugins {
	alias(libs.plugins.androidApplication)
	alias(libs.plugins.kotlin.android)
	alias(libs.plugins.composeMultiplatformPlugin)
}

val keystoreProperties = Properties()
val keystorePropertiesFile = rootProject.file("keystore.properties")
if (keystorePropertiesFile.exists()) {
	keystorePropertiesFile.inputStream().use { keystoreProperties.load(it) }
}

android {
	namespace = "com.sedate.kodet"
	compileSdk {
		version = release(
			libs.versions.android.compileSdk.get()
				.toInt()
		)
	}

	defaultConfig {
		applicationId = "com.sedate.kodet"
		minSdk = libs.versions.android.minSdk.get()
			.toInt()
		targetSdk = libs.versions.android.targetSdk.get()
			.toInt()
		versionCode = libs.versions.android.buildVersion.get()
			.toInt()
		versionName = libs.versions.android.appVersion.get()
	}

	signingConfigs {
		create("release") {
			if (keystorePropertiesFile.exists()) {
				storeFile = rootProject.file(keystoreProperties.getProperty("storeFile"))
				storePassword = keystoreProperties.getProperty("storePassword")
				keyAlias = keystoreProperties.getProperty("keyAlias")
				keyPassword = keystoreProperties.getProperty("keyPassword")
			}
		}
	}


	buildTypes {
		getByName("release") {
			if (keystorePropertiesFile.exists()) {
				signingConfig = signingConfigs.getByName("release")
			}
			isMinifyEnabled = true
			isShrinkResources = true

			proguardFiles(
				getDefaultProguardFile("proguard-android-optimize.txt"),
				"proguard-rules.pro"
			)
		}
	}

	compileOptions {
		sourceCompatibility = JavaVersion.VERSION_21
		targetCompatibility = JavaVersion.VERSION_21
	}

	kotlin {
		compilerOptions {
			jvmTarget.set(JvmTarget.JVM_21)
		}
	}
}

dependencies {
	implementation(projects.composeApp)
	implementation(projects.core.ui)
	implementation(libs.koin.android)
	implementation(libs.threetenabp)
}