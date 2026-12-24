package app.morphe.patches.yandexmaps

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

private object DirectCallTrackingFetchFingerprint : Fingerprint(
    definingClass = "Lru/yandex/yandexmaps/multiplatform/directcalltracking/internal/d;",
    name = "b",
    returnType = "Ljava/lang/Object;",
    parameters = listOf(
        "Ljava/lang/String;",
        "Ljava/util/List;",
        "Ljava/lang/Long;",
        "Lkotlin/coroutines/jvm/internal/ContinuationImpl;",
    ),
)

@Suppress("unused")
val disableCallTrackingPatch = bytecodePatch(
    name = "Отключение подмены номеров (Call Tracking)",
    description = "Запрещает подмену телефонов организаций на трекинговые номера Яндекс Директа — звонки идут напрямую на реальный номер.",
    default = true,
) {
    compatibleWith(YANDEX_MAPS_COMPATIBILITY)

    execute {
        DirectCallTrackingFetchFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Lp5t;->a:Lp5t;
                return-object v0
            """.trimIndent(),
        )
    }
}
