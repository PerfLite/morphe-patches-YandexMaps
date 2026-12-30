package app.morphe.patches.yandexmaps

import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.BytecodePatchContext
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.Instruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.instruction.RegisterRangeInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

private const val EXTENSION_PACKAGE = "Lapp/morphe/extension/"

private fun Instruction.calledMethod(): String? {
    if (opcode !in INSTANCE_CALLS) return null
    val reference = (this as ReferenceInstruction).reference as? MethodReference ?: return null
    return "${reference.definingClass}->${reference.name}(${reference.parameterTypes.joinToString("")})${reference.returnType}"
}

private val INSTANCE_CALLS = setOf(
    Opcode.INVOKE_VIRTUAL,
    Opcode.INVOKE_VIRTUAL_RANGE,
    Opcode.INVOKE_INTERFACE,
    Opcode.INVOKE_INTERFACE_RANGE,
)

/**
 * Заменяет во всём приложении вызовы методов объекта на статические методы расширения с объектом первым аргументом.
 *
 * @return число заменённых вызовов.
 */
internal fun BytecodePatchContext.redirectCalls(vararg targets: Pair<String, String>): Int {
    val replacements = targets.toMap()
    val classes = mutableListOf<String>()

    classDefForEach { classDef ->
        if (!classDef.type.startsWith(EXTENSION_PACKAGE) &&
            classDef.methods.any { method ->
                method.implementation?.instructions?.any { it.calledMethod() in replacements } == true
            }
        ) {
            classes += classDef.type
        }
    }

    var count = 0
    classes.forEach { type ->
        mutableClassDefBy(type).methods.forEach { method ->
            method.implementation?.instructions?.toList()?.forEachIndexed { index, instruction ->
                val replacement = replacements[instruction.calledMethod()] ?: return@forEachIndexed
                method.replaceInstruction(
                    index,
                    when (instruction) {
                        is RegisterRangeInstruction -> {
                            val last = instruction.startRegister + instruction.registerCount - 1
                            "invoke-static/range { v${instruction.startRegister} .. v$last }, $replacement"
                        }

                        else -> {
                            instruction as FiveRegisterInstruction
                            val registers = with(instruction) {
                                listOf(registerC, registerD, registerE, registerF, registerG).take(registerCount)
                            }
                            "invoke-static { ${registers.joinToString { "v$it" }} }, $replacement"
                        }
                    },
                )
                count++
            }
        }
    }
    return count
}
