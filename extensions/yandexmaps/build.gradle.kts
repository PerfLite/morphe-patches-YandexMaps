dependencies {
    compileOnly(project(":extensions:yandexmaps:stub"))
}

android {
    compileSdk = 36

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

// В приложении уже есть свой Kotlin: вторая копия kotlin.* с ним конфликтует.
configurations.configureEach {
    exclude(group = "org.jetbrains.kotlin")
}
