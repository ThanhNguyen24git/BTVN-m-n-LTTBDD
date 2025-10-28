plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.btvn004"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.btvn004"
        minSdk = 24
        targetSdk = 36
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // --- Các thư viện AndroidX cơ bản ---
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    // THÊM BOM ĐỂ QUẢN LÝ PHIÊN BẢN VÀ ĐẢM BẢO TƯƠNG THÍCH
    implementation(platform("com.google.firebase:firebase-bom:32.7.0")) // Ví dụ phiên bản, bạn nên kiểm tra phiên bản mới nhất

    // Thư viện Firebase Authentication
    implementation("com.google.firebase:firebase-auth-ktx")

    // THƯ VIỆN BẮT BUỘC: AppCompat (View System)
    // Cần cho class AppCompatActivity và findViewById
    implementation("androidx.appcompat:appcompat:1.6.1") // Phiên bản ổn định

    // THƯ VIỆN BẮT BUỘC: Material Components (View System)
    // Cung cấp Theme.MaterialComponents.DayNight.NoActionBar và các thuộc tính màu sắc bị thiếu
    implementation("com.google.android.material:material:1.11.0")

    // Thêm RecyclerView và ConstraintLayout (Đã có trong code trước đó)
    implementation("androidx.recyclerview:recyclerview:1.3.1")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // --- Các thư viện Compose hiện có (Giữ nguyên) ---
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3) // Compose Material3
    implementation("com.google.firebase:firebase-auth-ktx")
// Và bất kỳ thư viện Firebase nào khác bạn cần

    // ... Giữ nguyên các thư viện Test và Debug ...
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}