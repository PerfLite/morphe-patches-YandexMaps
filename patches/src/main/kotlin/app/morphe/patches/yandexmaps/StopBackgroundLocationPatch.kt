package app.morphe.patches.yandexmaps

import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.bytecodePatch
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.Instruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

private const val EXTENSION_CLASS = "Lapp/morphe/extension/yandexmaps/BackgroundLocation;"
private const val APP_PACKAGE = "Lru/yandex/yandexmaps/app/"
private const val MAPKIT = "Lcom/yandex/mapkit/MapKit;"
private const val QUALITY_SESSION = "Lcom/yandex/mapkit/location/LocationSequenceQualitySession;"

private val MAPKIT_LIFECYCLE = setOf("onStart", "onStop")

@Suppress("unused")
val stopBackgroundLocationPatch = bytecodePatch(
    name = "Отключение GPS в фоне",
    description = "Останавливает GPS, когда приложение свёрнуто. Без патча он работает, пока Android не завершит процесс, и сажает батарею. Ведение по маршруту, запись поездки и Android Auto продолжают получать координаты.",
    default = true,
) {
    compatibleWith(YANDEX_MAPS_COMPATIBILITY, YANDEX_NAVIGATOR_COMPATIBILITY)

    extendWith("extensions/yandexmaps.mpe")

    execute {
        // Приложение создаёт свой LocationManager и сессию качества координат, а при сворачивании зовёт только
        // MapKit.onStop(), который их не останавливает. Здесь оба объекта берутся на учёт.
        listOf("LocationManagerBinding", "LocationSequenceQualitySessionBinding").forEach { name ->
            val constructor = mutableClassDefBy("Lcom/yandex/mapkit/location/internal/$name;").methods.single {
                it.name == "<init>" && it.parameterTypes.size == 1
            }
            constructor.addInstruction(
                constructor.implementation!!.instructions.indexOfLast { it.opcode == Opcode.RETURN_VOID },
                "invoke-static { p0 }, $EXTENSION_CLASS->created(Ljava/lang/Object;)V",
            )
        }

        // Останавливать отменённую сессию нельзя: её нативного объекта уже нет.
        val cancels = redirectCalls(
            "$QUALITY_SESSION->cancel()V" to "$EXTENSION_CLASS->cancel($QUALITY_SESSION)V",
        )
        if (cancels == 0) throw PatchException("LocationSequenceQualitySession.cancel() не найден")

        // Служба ведения может запуститься, когда приложение свёрнуто: GPS нужен сразу, а не при следующей проверке.
        redirectCalls(
            "Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;" to
                "$EXTENSION_CLASS->startForegroundService(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;",
        )

        // Уход приложения в фон и возврат: единственный класс, который передаёт их в MapKit.
        // MapKit.onStop() в app/redux вызывается при открытом приложении, поверх карты.
        val lifecycleClasses = mutableListOf<String>()
        classDefForEach { classDef ->
            if (classDef.type.startsWith(APP_PACKAGE) &&
                !classDef.type.removePrefix(APP_PACKAGE).contains('/') &&
                classDef.methods.any { method ->
                    method.implementation?.instructions?.any { it.mapKitLifecycle() == "onStop" } == true
                }
            ) {
                lifecycleClasses += classDef.type
            }
        }
        val calls = mutableSetOf<String>()
        mutableClassDefBy(lifecycleClasses.single()).methods.forEach { method ->
            val instructions = method.implementation?.instructions?.toList() ?: return@forEach
            // С конца, чтобы вставка не сдвигала ещё не обработанные вызовы.
            instructions.withIndex().reversed().forEach { (index, instruction) ->
                val name = instruction.mapKitLifecycle() ?: return@forEach
                method.addInstruction(index + 1, "invoke-static { }, $EXTENSION_CLASS->$name()V")
                calls += name
            }
        }
        if (calls != MAPKIT_LIFECYCLE) throw PatchException("Найдены не все вызовы MapKit: $calls")
    }
}

private fun Instruction.mapKitLifecycle(): String? {
    if (opcode != Opcode.INVOKE_INTERFACE) return null
    val reference = (this as ReferenceInstruction).reference as MethodReference
    return reference.name.takeIf { reference.definingClass == MAPKIT && it in MAPKIT_LIFECYCLE }
}
