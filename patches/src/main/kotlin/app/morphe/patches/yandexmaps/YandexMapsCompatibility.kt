package app.morphe.patches.yandexmaps

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

val YANDEX_MAPS_COMPATIBILITY = Compatibility(
    name = "Яндекс Карты",
    packageName = "ru.yandex.yandexmaps",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFF3333,
    targets = listOf(
        AppTarget(
            version = "32.1.3",
            versionCode = 739757580,
            minSdk = 26,
            description = "Яндекс Карты для Android",
        ),
    ),
)

// Навигатор собран из того же кода, что и Карты.
val YANDEX_NAVIGATOR_COMPATIBILITY = Compatibility(
    name = "Яндекс Навигатор",
    packageName = "ru.yandex.yandexnavi",
    apkFileType = ApkFileType.APK,
    appIconColor = 0xFFCC00,
    targets = listOf(
        AppTarget(
            version = "32.1.3",
            versionCode = 739757570,
            minSdk = 26,
            description = "Яндекс Навигатор для Android",
        ),
    ),
)
