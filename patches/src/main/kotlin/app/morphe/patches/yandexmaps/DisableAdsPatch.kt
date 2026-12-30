package app.morphe.patches.yandexmaps

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

private object AdsSubscriptionGatingFingerprint : Fingerprint(
    returnType = "Z",
    parameters = listOf(
        "Lru/yandex/yandexmaps/multiplatform/maps/subscription/api/MapsSubscriptionStatus;",
        "Lru/yandex/yandexmaps/multiplatform/ads/subscription/gating/api/AdsSubscriptionDisableableFormat;",
    ),
)

private object YandexAdsInitializeProviderFingerprint : Fingerprint(
    definingClass = "Lcom/yandex/mobile/ads/core/initializer/YandexAdsInitializeProvider;",
    name = "onCreate",
    returnType = "Z",
    parameters = listOf(),
)

@Suppress("unused")
val disableAdsPatch = bytecodePatch(
    name = "Отключение рекламы",
    description = "Отключает георекламу (билборды, брендированные пины, баннеры маршрута и при остановке, промо-объекты) через встроенный механизм подписки и блокирует автоинициализацию Yandex Mobile Ads SDK.",
    default = true,
) {
    compatibleWith(YANDEX_MAPS_COMPATIBILITY, YANDEX_NAVIGATOR_COMPATIBILITY)

    execute {
        AdsSubscriptionGatingFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """.trimIndent(),
        )

        YandexAdsInitializeProviderFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """.trimIndent(),
        )
    }
}
