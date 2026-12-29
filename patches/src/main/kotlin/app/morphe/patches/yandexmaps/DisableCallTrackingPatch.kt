package app.morphe.patches.yandexmaps

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.patch.bytecodePatch
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.ClassDef
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import com.android.tools.smali.dexlib2.iface.reference.StringReference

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

private fun ClassDef.isFailResult() = methods.any { method ->
    method.name == "toString" && method.implementation?.instructions?.any {
        ((it as? ReferenceInstruction)?.reference as? StringReference)?.string == "Fail"
    } == true
}

@Suppress("unused")
val disableCallTrackingPatch = bytecodePatch(
    name = "Отключение подмены номеров (Call Tracking)",
    description = "Запрещает подмену телефонов организаций на трекинговые номера Яндекс Директа — звонки идут напрямую на реальный номер.",
    default = true,
) {
    compatibleWith(YANDEX_MAPS_COMPATIBILITY, YANDEX_NAVIGATOR_COMPATIBILITY)

    execute {
        val method = DirectCallTrackingFetchFingerprint.method

        // Ответ «номера для подмены не получены» — синглтон с toString() == "Fail", имя класса в каждой сборке своё.
        val fail = method.instructions
            .filter { it.opcode == Opcode.SGET_OBJECT }
            .map { (it as ReferenceInstruction).reference as FieldReference }
            .distinctBy { it.definingClass }
            .single { field -> field.type == field.definingClass && classDefByOrNull(field.type)?.isFailResult() == true }

        method.addInstructions(
            0,
            """
                sget-object v0, ${fail.definingClass}->${fail.name}:${fail.type}
                return-object v0
            """.trimIndent(),
        )
    }
}
