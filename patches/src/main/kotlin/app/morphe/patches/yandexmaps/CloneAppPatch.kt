package app.morphe.patches.yandexmaps

import app.morphe.patcher.patch.Option
import app.morphe.patcher.patch.resourcePatch
import app.morphe.patcher.patch.stringOption
import org.w3c.dom.Element

private lateinit var packageNameOption: Option<String>

@Suppress("unused")
val cloneAppPatch = resourcePatch(
    name = "Клонирование приложения",
    description = "Добавляет к имени пакета .morphe (или задаёт своё имя), меняет разрешения и authorities провайдеров для установки рядом с официальным приложением.",
    default = false,
) {
    compatibleWith(YANDEX_MAPS_COMPATIBILITY, YANDEX_NAVIGATOR_COMPATIBILITY)

    packageNameOption = stringOption(
        key = "packageName",
        default = "Default",
        values = mapOf("Default" to "Default"),
        title = "Имя пакета",
        description = "Новое имя пакета для клона (Default = имя пакета приложения с .morphe на конце).",
        required = true,
    ) {
        it == "Default" || it!!.matches(Regex("^[a-z]\\w*(\\.[a-z]\\w*)+$"))
    }

    finalize {
        val packageName = packageMetadata.packageName
        val replacement = packageNameOption.value
        val newPackageName = if (replacement != packageNameOption.default) {
            replacement!!
        } else {
            "$packageName.morphe"
        }
        val providerStringResources = mutableSetOf<String>()

        document("AndroidManifest.xml").use { document ->
            val manifest = document.documentElement
            manifest.setAttribute("package", newPackageName)

            // Remove split APK enforcement attributes for standalone installation.
            manifest.removeAttribute("android:requiredSplitTypes")
            manifest.removeAttribute("android:splitTypes")
            manifest.removeAttribute("android:isSplitRequired")

            val metaDataList = document.getElementsByTagName("meta-data")
            val splitMetaToRemove = mutableListOf<Element>()
            for (i in 0 until metaDataList.length) {
                val meta = metaDataList.item(i) as? Element ?: continue
                val name = meta.getAttribute("android:name")
                if (name == "com.android.vending.splits.required" || name == "com.android.vending.splits") {
                    splitMetaToRemove.add(meta)
                }
            }
            splitMetaToRemove.forEach { it.parentNode?.removeChild(it) }

            // Rename custom permissions to avoid INSTALL_FAILED_DUPLICATE_PERMISSION.
            val permissions = document.getElementsByTagName("permission")
            val permissionMap = mutableMapOf<String, String>()
            for (i in 0 until permissions.length) {
                val perm = permissions.item(i) as? Element ?: continue
                val oldName = perm.getAttribute("android:name")
                if (oldName.startsWith('.') || oldName.isBlank()) continue
                val newName = if (oldName.contains(packageName)) {
                    oldName.replace(packageName, newPackageName)
                } else {
                    "${newPackageName}_$oldName"
                }
                perm.setAttribute("android:name", newName)
                permissionMap[oldName] = newName
            }

            val usesPermissions = document.getElementsByTagName("uses-permission")
            for (i in 0 until usesPermissions.length) {
                val up = usesPermissions.item(i) as? Element ?: continue
                val oldName = up.getAttribute("android:name")
                val mapped = permissionMap[oldName]
                    ?: if (oldName.startsWith("$packageName.")) oldName.replaceFirst(packageName, newPackageName) else null
                if (mapped != null) {
                    up.setAttribute("android:name", mapped)
                }
            }

            // Update permission attributes and taskAffinity across all elements.
            val allElements = document.getElementsByTagName("*")
            for (i in 0 until allElements.length) {
                val el = allElements.item(i) as? Element ?: continue
                for (attr in listOf("android:permission", "android:readPermission", "android:writePermission")) {
                    if (el.hasAttribute(attr)) {
                        val v = el.getAttribute(attr)
                        val mapped = permissionMap[v]
                            ?: if (v.startsWith("$packageName.")) v.replaceFirst(packageName, newPackageName) else null
                        if (mapped != null) {
                            el.setAttribute(attr, mapped)
                        }
                    }
                }
                if (el.hasAttribute("android:taskAffinity")) {
                    val ta = el.getAttribute("android:taskAffinity")
                    if (ta.contains(packageName)) {
                        el.setAttribute("android:taskAffinity", ta.replace(packageName, newPackageName))
                    }
                }
            }

            // Rename all content provider authorities to prevent INSTALL_FAILED_CONFLICTING_PROVIDER.
            val providers = document.getElementsByTagName("provider")
            for (i in 0 until providers.length) {
                val provider = providers.item(i) as? Element ?: continue
                val raw = provider.getAttribute("android:authorities")
                if (raw.isBlank()) continue
                val newAuthorities = raw.split(';').map { auth ->
                    when {
                        auth.startsWith("@string/") -> {
                            providerStringResources.add(auth.removePrefix("@string/"))
                            auth
                        }
                        auth.contains(packageName) -> auth.replace(packageName, newPackageName)
                        else -> "${newPackageName}_$auth"
                    }
                }
                provider.setAttribute("android:authorities", newAuthorities.joinToString(";"))
            }
        }

        if (providerStringResources.isNotEmpty()) {
            document("res/values/strings.xml").use { document ->
                val strings = document.getElementsByTagName("string")
                for (i in 0 until strings.length) {
                    val node = strings.item(i) as? Element ?: continue
                    val name = node.getAttribute("name")
                    if (name in providerStringResources) {
                        val authority = node.textContent
                        node.textContent = if (authority.contains(packageName)) {
                            authority.replace(packageName, newPackageName)
                        } else {
                            "${newPackageName}_$authority"
                        }
                    }
                }
            }
        }
    }
}
