// build.gradle.kts (Module: app)

plugins {
    id("com.android.application")
    // 'com.google.gms.google-services' 플러그인 적용을 제거했습니다.
}

android {
    namespace = "com.cookandroid.patrolrobotapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.cookandroid.patrolrobotapp"
        minSdk = 26
        targetSdk = 34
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

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // ----------------------------------------------------------------------
    // 1. Retrofit (HTTP 통신) & GSON (JSON 변환)
    // ----------------------------------------------------------------------
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // ----------------------------------------------------------------------
    // 2. AndroidX & UI 기본 라이브러리
    // ----------------------------------------------------------------------
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    implementation("androidx.cardview:cardview:1.0.0")
    implementation("androidx.gridlayout:gridlayout:1.0.0")

    implementation("org.java-websocket:Java-WebSocket:1.5.3")

    // 조이스틱 오픈소스.. 외부 라이브러리 사용
    //implementation("com.github.controlwear:virtualjoystick:1.10.1")

    // ----------------------------------------------------------------------
    // 3. 테스트 라이브러리 (버전 충돌 해결 적용)
    // ----------------------------------------------------------------------
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}