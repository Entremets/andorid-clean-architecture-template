plugins {
    alias(libs.plugins.android.library)


    // 启用序列化插件，这样才能使用 @Serializable 注解
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp) // 启用 KSP 用于 Hilt
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.example.mengmengda.core.network"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)



    // 核心网络库
    implementation(libs.retrofit)
    implementation(libs.retrofit.kotlinx.serialization) // 转换器
    implementation(libs.okhttp.logging) // 日志拦截器
    implementation(libs.okhttp)

    // 序列化库 (推荐 kotlinx-serialization，比 Gson/Moshi 更快且类型安全)
    implementation(libs.kotlinx.serialization.json)

    // 协程支持
    implementation(libs.kotlinx.coroutines.core)

    // 依赖注入 (Hilt)
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)

}