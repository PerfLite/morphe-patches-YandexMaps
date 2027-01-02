package app.morphe.patches.yandexmaps

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

private object ScreenshotClientInitFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/screenshot/internal/ScreenshotClientModuleEntryPoint;",
    name = "initClientSide",
    returnType = "V",
)

private object ScreenshotClientActivatedFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/screenshot/internal/ScreenshotClientModuleEntryPoint;",
    name = "onActivated",
    returnType = "V",
    parameters = listOf(),
)

private object ScreenshotServiceInitFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/screenshot/internal/ScreenshotServiceModuleEntryPoint;",
    name = "initServiceSide",
    returnType = "V",
)

private object AccessibilityServiceInitFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/accessibility/internal/AccessibilityModuleEntryPoint;",
    name = "initServiceSide",
    returnType = "V",
)

private object IdSyncServiceInitFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/idsync/internal/IdSyncModuleEntryPoint;",
    name = "initServiceSide",
    returnType = "V",
)

private object EgressServiceInitFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/egress/internal/EgressModuleEntryPoint;",
    name = "initServiceSide",
    returnType = "V",
)

private object IdentityLightServiceInitFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/identitylight/internal/IdentityLightModuleEntryPoint;",
    name = "initServiceSide",
    returnType = "V",
)

private object InternalLocationServiceInitFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/locationinternal/internal/InternalLocationModuleEntryPoint;",
    name = "initServiceSide",
    returnType = "V",
)

private object InternalLocationEventHandlerFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/locationinternal/internal/InternalLocationModuleEntryPoint;",
    name = "getModuleEventServiceHandlerFactory",
    parameters = listOf(),
)

private object InternalLocationExtensionFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/locationinternal/internal/InternalLocationModuleEntryPoint;",
    name = "getLocationServiceExtension",
    parameters = listOf(),
)

private object NetworkQualityServiceInitFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/networkquality/internal/NetworkQualityModuleEntryPoint;",
    name = "initServiceSide",
    returnType = "V",
)

private object ActivityTransitionReceiverFingerprint : Fingerprint(
    definingClass = "Lru/yandex/yandexmaps/multiplatform/autostart/guidance/analytics/android/internal/triggers/ActivityTransitionReceiver;",
    name = "onReceive",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Landroid/content/Intent;"),
)

private object RootBeerNativeCheckFingerprint : Fingerprint(
    definingClass = "Lcom/scottyab/rootbeer/RootBeerNative;",
    name = "a",
    returnType = "Z",
    parameters = listOf(),
)

@Suppress("unused")
val disablePrivacyTrackingPatch = bytecodePatch(
    name = "Отключение скрытой слежки",
    description = "Блокирует модули AppMetrica для детекта скриншотов, служб Accessibility, синхронизации ID (idsync/identitylight), замеров сети (networkquality/egress), фоновой геолокации AppMetrica, а также трекер физической активности и проверку Root (RootBeer).",
    default = true,
) {
    compatibleWith(YANDEX_MAPS_COMPATIBILITY, YANDEX_NAVIGATOR_COMPATIBILITY)

    execute {
        val voidTargets = listOf(
            ScreenshotClientInitFingerprint,
            ScreenshotClientActivatedFingerprint,
            ScreenshotServiceInitFingerprint,
            AccessibilityServiceInitFingerprint,
            IdSyncServiceInitFingerprint,
            EgressServiceInitFingerprint,
            IdentityLightServiceInitFingerprint,
            InternalLocationServiceInitFingerprint,
            NetworkQualityServiceInitFingerprint,
            ActivityTransitionReceiverFingerprint,
        )

        voidTargets.forEach { fp ->
            fp.method.addInstructions(0, "return-void")
        }

        // Без initServiceSide обработчик событий модуля падает на каждом событии. AppMetrica сообщает об этом
        // новым событием, и процесс :AppMetrica крутится по кругу, пока не кончится память.
        listOf(
            InternalLocationEventHandlerFingerprint,
            InternalLocationExtensionFingerprint,
        ).forEach { fp ->
            fp.method.addInstructions(
                0,
                """
                    const/4 p0, 0x0
                    return-object p0
                """.trimIndent(),
            )
        }

        RootBeerNativeCheckFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """.trimIndent(),
        )
    }
}
