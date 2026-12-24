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
