android {
    namespace = "com.alrawda.invoices" // اترك قيمة namespace الحالية في ملفك
    compileSdk = 34 // أو القيمة الموجودة لديك

    defaultConfig {
        applicationId = "com.alrawda.invoices" // اترك القيمة الحالية
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
