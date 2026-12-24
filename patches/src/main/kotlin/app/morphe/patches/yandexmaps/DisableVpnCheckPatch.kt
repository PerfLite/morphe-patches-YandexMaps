package app.morphe.patches.yandexmaps

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

private object PassportInitCheckVpnFingerprint : Fingerprint(
    definingClass = "Lcom/yandex/passport/internal/PassportInitialization\$initCheckVpnStatus\$1\$1;",
    name = "invokeSuspend",
    returnType = "Ljava/lang/Object;",
)

private object VpnBlockerInitFingerprint : Fingerprint(
    definingClass = "Lru/yandex/yandexmaps/integrations/auth/vpnblocker/VpnBlockerSelfInitializable\$1;",
    name = "invokeSuspend",
    returnType = "Ljava/lang/Object;",
)

private object VpnChallengeActivityOnCreateFingerprint : Fingerprint(
    definingClass = "Lcom/yandex/passport/internal/ui/challenge/vpn/VpnChallengeActivity;",
    name = "onCreate",
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;"),
)

@Suppress("unused")
val disableVpnCheckPatch = bytecodePatch(
    name = "Отключение проверки VPN",
    description = "Отключает фоновую проверку статуса VPN в Yandex Passport SDK и блокировщик VPN (VpnChallengeActivity) в Яндекс Картах.",
    default = true,
) {
    compatibleWith(YANDEX_MAPS_COMPATIBILITY)

    execute {
        PassportInitCheckVpnFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
                return-object v0
            """.trimIndent(),
        )

        VpnBlockerInitFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
                return-object v0
            """.trimIndent(),
        )

        VpnChallengeActivityOnCreateFingerprint.method.addInstructions(
            0,
            """
                invoke-super {p0, p1}, Landroidx/fragment/app/t;->onCreate(Landroid/os/Bundle;)V
                invoke-virtual {p0}, Landroid/app/Activity;->finish()V
                return-void
            """.trimIndent(),
        )
    }
}
