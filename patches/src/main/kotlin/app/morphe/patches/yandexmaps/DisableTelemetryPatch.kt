package app.morphe.patches.yandexmaps

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

// AppMetrica fingerprints
private object AppMetricaActivateFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "activate",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Lio/appmetrica/analytics/AppMetricaConfig;",
    ),
)

private object AppMetricaActivateReporterFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "activateReporter",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Lio/appmetrica/analytics/ReporterConfig;",
    ),
)

private object AppMetricaEnableActivityAutoTrackingFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "enableActivityAutoTracking",
    returnType = "V",
    parameters = listOf("Landroid/app/Application;"),
)

private object AppMetricaReportEvent1Fingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportEvent",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

private object AppMetricaReportEvent2StrFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportEvent",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;"),
)

private object AppMetricaReportEvent2MapFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportEvent",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/util/Map;"),
)

private object AppMetricaReportAdRevenueFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportAdRevenue",
    returnType = "V",
    parameters = listOf("Lio/appmetrica/analytics/AdRevenue;"),
)

private object AppMetricaReportExternalAdRevenueFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportExternalAdRevenue",
    returnType = "V",
    parameters = listOf("[Ljava/lang/Object;"),
)

private object AppMetricaReportExternalAttributionFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportExternalAttribution",
    returnType = "V",
    parameters = listOf("Lio/appmetrica/analytics/ExternalAttribution;"),
)

private object AppMetricaRequestDeferredDeeplinkFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "requestDeferredDeeplink",
    returnType = "V",
    parameters = listOf("Lio/appmetrica/analytics/DeferredDeeplinkListener;"),
)

private object AppMetricaRequestDeferredDeeplinkParamsFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "requestDeferredDeeplinkParameters",
    returnType = "V",
    parameters = listOf("Lio/appmetrica/analytics/DeferredDeeplinkParametersListener;"),
)

private object AppMetricaRequestStartupParamsFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "requestStartupParams",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Lio/appmetrica/analytics/StartupParamsCallback;",
        "Ljava/util/List;",
    ),
)

private object AppMetricaResumeSessionFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "resumeSession",
    returnType = "V",
    parameters = listOf("Landroid/app/Activity;"),
)

private object AppMetricaPauseSessionFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "pauseSession",
    returnType = "V",
    parameters = listOf("Landroid/app/Activity;"),
)

private object AppMetricaSendEventsBufferFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "sendEventsBuffer",
    returnType = "V",
    parameters = listOf(),
)

private object AppMetricaInitWebViewReportingFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "initWebViewReporting",
    returnType = "V",
    parameters = listOf("Landroid/webkit/WebView;"),
)

private object AppMetricaRegisterAnrListenerFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "registerAnrListener",
    returnType = "V",
    parameters = listOf("Lio/appmetrica/analytics/AnrListener;"),
)

private object AppMetricaPutAppEnvFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "putAppEnvironmentValue",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;"),
)

private object AppMetricaPutErrorEnvFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "putErrorEnvironmentValue",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;"),
)

private object AppMetricaClearAppEnvFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "clearAppEnvironment",
    returnType = "V",
    parameters = listOf(),
)

private object AppMetricaReportAppOpenActivityFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportAppOpen",
    returnType = "V",
    parameters = listOf("Landroid/app/Activity;"),
)

private object AppMetricaReportAppOpenIntentFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportAppOpen",
    returnType = "V",
    parameters = listOf("Landroid/content/Intent;"),
)

private object AppMetricaReportAppOpenStringFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportAppOpen",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

private object AppMetricaReportAnrFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportAnr",
    returnType = "V",
    parameters = listOf("Ljava/util/Map;"),
)

private object AppMetricaReportECommerceFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportECommerce",
    returnType = "V",
    parameters = listOf("Lio/appmetrica/analytics/ecommerce/ECommerceEvent;"),
)

private object AppMetricaReportError2StrFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportError",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;"),
)

private object AppMetricaReportError3Fingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportError",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/Throwable;"),
)

private object AppMetricaReportError2ThrowableFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportError",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/Throwable;"),
)

private object AppMetricaReportRevenueFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportRevenue",
    returnType = "V",
    parameters = listOf("Lio/appmetrica/analytics/Revenue;"),
)

private object AppMetricaReportUnhandledExceptionFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportUnhandledException",
    returnType = "V",
    parameters = listOf("Ljava/lang/Throwable;"),
)

private object AppMetricaReportUserProfileFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "reportUserProfile",
    returnType = "V",
    parameters = listOf("Lio/appmetrica/analytics/profile/UserProfile;"),
)

private object AppMetricaSetAdvIdentifiersTrackingFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "setAdvIdentifiersTracking",
    returnType = "V",
    parameters = listOf("Z"),
)

private object AppMetricaSetDataSendingEnabledFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "setDataSendingEnabled",
    returnType = "V",
    parameters = listOf("Z"),
)

private object AppMetricaSetLocationFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "setLocation",
    returnType = "V",
    parameters = listOf("Landroid/location/Location;"),
)

private object AppMetricaSetLocationTrackingFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "setLocationTracking",
    returnType = "V",
    parameters = listOf("Z"),
)

private object AppMetricaSetUserProfileIdFingerprint : Fingerprint(
    definingClass = "Lio/appmetrica/analytics/AppMetrica;",
    name = "setUserProfileID",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

// AppsFlyer fingerprints
private object AppsFlyerInitFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "init",
    returnType = "Lcom/appsflyer/AppsFlyerLib;",
    parameters = listOf(
        "Ljava/lang/String;",
        "Lcom/appsflyer/share/AppsFlyerConversionListener;",
        "Landroid/content/Context;",
    ),
)

private object AppsFlyerStart0Fingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "start",
    returnType = "V",
    parameters = listOf(),
)

private object AppsFlyerStart1Fingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "start",
    returnType = "V",
    parameters = listOf("Lcom/appsflyer/share/attribution/AppsFlyerRequestListener;"),
)

private object AppsFlyerLogEvent3Fingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "logEvent",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Ljava/util/Map;",
    ),
)

private object AppsFlyerLogEvent4Fingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "logEvent",
    returnType = "V",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Ljava/util/Map;",
        "Lcom/appsflyer/share/attribution/AppsFlyerRequestListener;",
    ),
)

private object AppsFlyerLogLocationFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "logLocation",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "D", "D"),
)

private object AppsFlyerLogSessionFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "logSession",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;"),
)

private object AppsFlyerLogAdRevenueFingerprint : Fingerprint(
    definingClass = "Lcom/appsflyer/internal/AFa1tSDK;",
    name = "logAdRevenue",
    returnType = "V",
    parameters = listOf("Lcom/appsflyer/share/AFAdRevenueData;", "Ljava/util/Map;"),
)

// Firebase Crashlytics fingerprints
private object CrashlyticsRecordExceptionFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
    name = "recordException",
    returnType = "V",
    parameters = listOf("Ljava/lang/Throwable;"),
)

private object CrashlyticsSendUnsentReportsFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
    name = "sendUnsentReports",
    returnType = "V",
    parameters = listOf(),
)

private object CrashlyticsLogFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
    name = "log",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

// RuStore Metrics fingerprint
private object RuStoreSendMetricsJobFingerprint : Fingerprint(
    definingClass = "Lru/rustore/sdk/metrics/internal/presentation/SendMetricsEventJobService;",
    name = "onStartJob",
    returnType = "Z",
    parameters = listOf("Landroid/app/job/JobParameters;"),
)

// Silent AppMetrica push receiver fingerprint
private object SilentMetricaPushReceiverFingerprint : Fingerprint(
    definingClass = "Lru/yandex/yandexmaps/push/silent/SilentMetricaPushReceiver;",
    name = "onReceive",
    returnType = "V",
    parameters = listOf("Landroid/content/Context;", "Landroid/content/Intent;"),
)

@Suppress("unused")
val disableTelemetryPatch = bytecodePatch(
    name = "Отключение телеметрии и аналитики",
    description = "Отключает сбор и отправку данных в AppMetrica, AppsFlyer, Firebase Crashlytics, RuStore Metrics и тихие трекинговые пуши.",
    default = true,
) {
    compatibleWith(YANDEX_MAPS_COMPATIBILITY, YANDEX_NAVIGATOR_COMPATIBILITY)

    execute {
        val voidTargets = listOf(
            AppMetricaActivateFingerprint,
            AppMetricaActivateReporterFingerprint,
            AppMetricaEnableActivityAutoTrackingFingerprint,
            AppMetricaReportEvent1Fingerprint,
            AppMetricaReportEvent2StrFingerprint,
            AppMetricaReportEvent2MapFingerprint,
            AppMetricaReportAdRevenueFingerprint,
            AppMetricaReportExternalAdRevenueFingerprint,
            AppMetricaReportExternalAttributionFingerprint,
            AppMetricaRequestDeferredDeeplinkFingerprint,
            AppMetricaRequestDeferredDeeplinkParamsFingerprint,
            AppMetricaRequestStartupParamsFingerprint,
            AppMetricaResumeSessionFingerprint,
            AppMetricaPauseSessionFingerprint,
            AppMetricaSendEventsBufferFingerprint,
            AppMetricaInitWebViewReportingFingerprint,
            AppMetricaRegisterAnrListenerFingerprint,
            AppMetricaPutAppEnvFingerprint,
            AppMetricaPutErrorEnvFingerprint,
            AppMetricaClearAppEnvFingerprint,
            AppMetricaReportAppOpenActivityFingerprint,
            AppMetricaReportAppOpenIntentFingerprint,
            AppMetricaReportAppOpenStringFingerprint,
            AppMetricaReportAnrFingerprint,
            AppMetricaReportECommerceFingerprint,
            AppMetricaReportError2StrFingerprint,
            AppMetricaReportError3Fingerprint,
            AppMetricaReportError2ThrowableFingerprint,
            AppMetricaReportRevenueFingerprint,
            AppMetricaReportUnhandledExceptionFingerprint,
            AppMetricaReportUserProfileFingerprint,
            AppMetricaSetAdvIdentifiersTrackingFingerprint,
            AppMetricaSetDataSendingEnabledFingerprint,
            AppMetricaSetLocationFingerprint,
            AppMetricaSetLocationTrackingFingerprint,
            AppMetricaSetUserProfileIdFingerprint,
            AppsFlyerStart0Fingerprint,
            AppsFlyerStart1Fingerprint,
            AppsFlyerLogEvent3Fingerprint,
            AppsFlyerLogEvent4Fingerprint,
            AppsFlyerLogLocationFingerprint,
            AppsFlyerLogSessionFingerprint,
            AppsFlyerLogAdRevenueFingerprint,
            CrashlyticsRecordExceptionFingerprint,
            CrashlyticsSendUnsentReportsFingerprint,
            CrashlyticsLogFingerprint,
            SilentMetricaPushReceiverFingerprint,
        )

        voidTargets.forEach { fp ->
            fp.method.addInstructions(0, "return-void")
        }

        AppsFlyerInitFingerprint.method.addInstructions(0, "return-object p0")

        RuStoreSendMetricsJobFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """.trimIndent(),
        )
    }
}
