package app.morphe.patches.yandexmaps

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

private object IntroStarterShowScreensFingerprint : Fingerprint(
    definingClass = "Lru/yandex/yandexmaps/intro/coordinator/a;",
    name = "c",
    returnType = "Lyam1;",
    parameters = listOf("Lru/yandex/yandexmaps/intro/coordinator/a;"),
)

@Suppress("unused")
val skipOnboardingPatch = bytecodePatch(
    name = "Пропуск онбординга",
    description = "Скрывает приветственные экраны при первом запуске («Хорошие места», запрос уведомлений, промо и другие интро-экраны).",
    default = true,
) {
    compatibleWith(YANDEX_MAPS_COMPATIBILITY)

    execute {
        IntroStarterShowScreensFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Lru/yandex/yandexmaps/intro/coordinator/IntroResult;->NOT_SHOWN:Lru/yandex/yandexmaps/intro/coordinator/IntroResult;
                invoke-static {v0}, Lyam1;->h(Ljava/lang/Object;)Lyam1;
                move-result-object v0
                return-object v0
            """.trimIndent(),
        )
    }
}
