plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.android)
//  id("com.google.devtools.ksp") version "2.0.21-1.0.27" apply true
  id("org.jetbrains.kotlin.kapt") // ✅
  id("com.google.gms.google-services")
}

android {
  namespace = "com.ru.app.kubik.lesson3_m12"
  compileSdk = 35

  defaultConfig {
    applicationId = "com.ru.app.kubik.lesson3_m12"
    minSdk = 28
    targetSdk = 35
    versionCode = 1
    versionName = "1.0"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  buildTypes {
    release {
      isMinifyEnabled = false
      proguardFiles(
        getDefaultProguardFile("proguard-android-optimize.txt"),
        "proguard-rules.pro"
      )
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
  }
  kotlinOptions {
    jvmTarget = "1.8"
  }

  buildFeatures {
    viewBinding = true
  }
}

dependencies {

//    implementation(libs.androidx.core.ktx)
  implementation(libs.androidx.appcompat)
  implementation(libs.material)
//    implementation(libs.androidx.activity)
  implementation(libs.androidx.constraintlayout)
  implementation(libs.firebase.auth)
  implementation(libs.androidx.credentials)
  implementation(libs.androidx.credentials.play.services.auth)
  implementation(libs.googleid)
  testImplementation(libs.junit)
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.espresso.core)

  //NavHost
  val navVersion = "2.9.3"
  implementation("androidx.navigation:navigation-fragment:$navVersion")
  implementation("androidx.navigation:navigation-ui:$navVersion")

  ///CircleIndicator
  implementation("me.relex:circleindicator:1.3.2")
  implementation("me.relex:circleindicator:2.1.6")

  //Room
  val roomVersion = "2.7.2"
  implementation("androidx.room:room-runtime:$roomVersion")
  kapt("androidx.room:room-compiler:$roomVersion")
  implementation("androidx.room:room-ktx:$roomVersion")

  ///Firebase
  implementation(platform("com.google.firebase:firebase-bom:34.1.0"))
  implementation("com.google.firebase:firebase-analytics")
  implementation("com.google.android.gms:play-services-auth:21.0.0")

  implementation("com.google.firebase:firebase-auth")

  // Also add the dependencies for the Credential Manager libraries and specify their versions
  implementation("androidx.credentials:credentials:1.3.0")
  implementation("androidx.credentials:credentials-play-services-auth:1.3.0")
  implementation("com.google.android.libraries.identity.googleid:googleid:1.1.1")
}