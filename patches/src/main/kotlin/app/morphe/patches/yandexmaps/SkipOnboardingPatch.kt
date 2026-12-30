package app.morphe.patches.yandexmaps

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import com.android.tools.smali.dexlib2.AccessFlags

private object IntroStarterShowScreensFingerprint : Fingerprint(
    definingClass = "Lru/yandex/yandexmaps/intro/coordinator/a;",
    name = "c",
    parameters = listOf("Lru/yandex/yandexmaps/intro/coordinator/a;"),
)

@Suppress("unused")
val skipOnboardingPatch = bytecodePatch(
    name = "Пропуск онбординга",
    description = "Скрывает приветственные экраны при первом запуске («Хорошие места», запрос уведомлений, промо и другие интро-экраны).",
    default = true,
) {
    compatibleWith(YANDEX_MAPS_COMPATIBILITY, YANDEX_NAVIGATOR_COMPATIBILITY)

    execute {
        val method = IntroStarterShowScreensFingerprint.method

        // Single.just(value): имя класса Single в каждой сборке своё.
        val single = method.returnType
        val just = classDefBy(single).methods.single {
            AccessFlags.STATIC.isSet(it.accessFlags) &&
                it.returnType == single &&
                it.parameterTypes.map(CharSequence::toString) == listOf("Ljava/lang/Object;")
        }

        method.addInstructions(
            0,
            """
                sget-object v0, Lru/yandex/yandexmaps/intro/coordinator/IntroResult;->NOT_SHOWN:Lru/yandex/yandexmaps/intro/coordinator/IntroResult;
                invoke-static {v0}, $single->${just.name}(Ljava/lang/Object;)$single
                move-result-object v0
                return-object v0
            """.trimIndent(),
        )
    }
}
