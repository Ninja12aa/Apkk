package com.onesignal.debug.internal.logging.otel.android;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.onesignal.common.OneSignalUtils;
import com.onesignal.common.OneSignalWrapper;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.config.ConfigModelStoreKt;
import com.onesignal.core.internal.features.IFeatureManager;
import com.onesignal.core.internal.http.OneSignalService;
import com.onesignal.debug.LogLevel;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.otel.IOtelPlatformProvider;
import io.sentry.ProfilingTraceData;
import java.util.List;
import java.util.Map;
import kotlin.KotlinVersion;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OtelPlatformProvider.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b!\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010W\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010XR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0014\u0010\u001a\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000fR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0013\u001a\u0004\b\u001f\u0010\u000fR\u0014\u0010!\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u000fR\u0014\u0010#\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u000fR\u0014\u0010%\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u000fR \u0010'\u001a\b\u0012\u0004\u0012\u00020\n0(8VX\u0096\u0004¢\u0006\f\u0012\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010.\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\u00020.X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u001b\u00103\u001a\u00020.8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0013\u001a\u0004\b3\u00102R\u0016\u00105\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u000fR\u0014\u00107\u001a\u000208X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001d\u0010;\u001a\u0004\u0018\u00010\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u0013\u001a\u0004\b<\u0010\u000fR\u0014\u0010>\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u000fR\u0014\u0010@\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u000fR\u0014\u0010B\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u000fR\u0014\u0010D\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010:R\u001d\u0010F\u001a\u0004\u0018\u00010\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u0013\u001a\u0004\bG\u0010\u000fR#\u0010I\u001a\u0004\u0018\u00010\n8VX\u0096\u0084\u0002¢\u0006\u0012\n\u0004\bL\u0010\u0013\u0012\u0004\bJ\u0010*\u001a\u0004\bK\u0010\u000fR\u0014\u0010M\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u000fR\u0014\u0010O\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010\u000fR\u0016\u0010Q\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010\u000fR\u0016\u0010S\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010\u000fR\u0016\u0010U\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010\u000f¨\u0006Y"}, d2 = {"Lcom/onesignal/debug/internal/logging/otel/android/OtelPlatformProvider;", "Lcom/onesignal/otel/IOtelPlatformProvider;", ConfigModelStoreKt.CONFIG_NAME_SPACE, "Lcom/onesignal/debug/internal/logging/otel/android/OtelPlatformProviderConfig;", "featureManagerProvider", "Lkotlin/Function0;", "Lcom/onesignal/core/internal/features/IFeatureManager;", "(Lcom/onesignal/debug/internal/logging/otel/android/OtelPlatformProviderConfig;Lkotlin/jvm/functions/Function0;)V", "additionalVersionAttributes", "", "", "getAdditionalVersionAttributes", "()Ljava/util/Map;", "apiBaseUrl", "getApiBaseUrl", "()Ljava/lang/String;", "appId", "getAppId", "appId$delegate", "Lkotlin/Lazy;", "appIdForHeaders", "getAppIdForHeaders", "appPackageId", "getAppPackageId", "appState", "getAppState", "appVersion", "getAppVersion", "context", "Landroid/content/Context;", "crashStoragePath", "getCrashStoragePath", "crashStoragePath$delegate", "currentThreadName", "getCurrentThreadName", "deviceManufacturer", "getDeviceManufacturer", "deviceModel", "getDeviceModel", "enabledFeatureFlags", "", "getEnabledFeatureFlags$annotations", "()V", "getEnabledFeatureFlags", "()Ljava/util/List;", "getIsInForeground", "", "idResolver", "Lcom/onesignal/debug/internal/logging/otel/android/OtelIdResolver;", "isOtelExporterLoggingEnabled", "()Z", "isRemoteLoggingEnabled", "isRemoteLoggingEnabled$delegate", "kotlinVersion", "getKotlinVersion", "minFileAgeForReadMillis", "", "getMinFileAgeForReadMillis", "()J", "onesignalId", "getOnesignalId", "onesignalId$delegate", "osBuildId", "getOsBuildId", "osName", "getOsName", "osVersion", "getOsVersion", "processUptime", "getProcessUptime", "pushSubscriptionId", "getPushSubscriptionId", "pushSubscriptionId$delegate", "remoteLogLevel", "getRemoteLogLevel$annotations", "getRemoteLogLevel", "remoteLogLevel$delegate", "sdkBase", "getSdkBase", "sdkBaseVersion", "getSdkBaseVersion", "sdkWrapper", "getSdkWrapper", "sdkWrapperVersion", "getSdkWrapperVersion", "swiftVersion", "getSwiftVersion", "getInstallId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class OtelPlatformProvider implements IOtelPlatformProvider {
    private final Map<String, String> additionalVersionAttributes;
    private final String apiBaseUrl;

    /* renamed from: appId$delegate, reason: from kotlin metadata */
    private final Lazy appId;
    private final String appPackageId;
    private final String appVersion;
    private final Context context;

    /* renamed from: crashStoragePath$delegate, reason: from kotlin metadata */
    private final Lazy crashStoragePath;
    private final String deviceManufacturer;
    private final String deviceModel;
    private final Function0<IFeatureManager> featureManagerProvider;
    private final Function0<Boolean> getIsInForeground;
    private final OtelIdResolver idResolver;
    private final boolean isOtelExporterLoggingEnabled;

    /* renamed from: isRemoteLoggingEnabled$delegate, reason: from kotlin metadata */
    private final Lazy isRemoteLoggingEnabled;
    private final String kotlinVersion;
    private final long minFileAgeForReadMillis;

    /* renamed from: onesignalId$delegate, reason: from kotlin metadata */
    private final Lazy onesignalId;
    private final String osBuildId;
    private final String osName;
    private final String osVersion;

    /* renamed from: pushSubscriptionId$delegate, reason: from kotlin metadata */
    private final Lazy pushSubscriptionId;

    /* renamed from: remoteLogLevel$delegate, reason: from kotlin metadata */
    private final Lazy remoteLogLevel;
    private final String sdkBase;
    private final String sdkBaseVersion;
    private final String sdkWrapper;
    private final String sdkWrapperVersion;
    private final String swiftVersion;

    public static /* synthetic */ void getEnabledFeatureFlags$annotations() {
    }

    public static /* synthetic */ void getRemoteLogLevel$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OtelPlatformProvider(final OtelPlatformProviderConfig config, Function0<? extends IFeatureManager> featureManagerProvider) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(featureManagerProvider, "featureManagerProvider");
        this.featureManagerProvider = featureManagerProvider;
        this.appPackageId = config.getAppPackageId();
        this.appVersion = config.getAppVersion();
        Context context = config.getContext();
        this.context = context;
        this.getIsInForeground = config.getGetIsInForeground();
        this.idResolver = new OtelIdResolver(context);
        this.sdkBase = "android";
        this.sdkBaseVersion = OneSignalUtils.INSTANCE.getSdkVersion();
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        this.deviceManufacturer = MANUFACTURER;
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        this.deviceModel = MODEL;
        this.osName = "Android";
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        this.osVersion = RELEASE;
        String ID = Build.ID;
        Intrinsics.checkNotNullExpressionValue(ID, "ID");
        this.osBuildId = ID;
        this.sdkWrapper = OneSignalWrapper.getSdkType();
        this.sdkWrapperVersion = OneSignalWrapper.getSdkVersion();
        this.kotlinVersion = KotlinVersion.CURRENT.toString();
        this.additionalVersionAttributes = MapsKt.mapOf(TuplesKt.to(ProfilingTraceData.JsonKeys.ANDROID_API_LEVEL, String.valueOf(Build.VERSION.SDK_INT)));
        this.appId = LazyKt.lazy(new Function0<String>() { // from class: com.onesignal.debug.internal.logging.otel.android.OtelPlatformProvider$appId$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                OtelIdResolver otelIdResolver;
                otelIdResolver = OtelPlatformProvider.this.idResolver;
                return otelIdResolver.resolveAppId();
            }
        });
        this.onesignalId = LazyKt.lazy(new Function0<String>() { // from class: com.onesignal.debug.internal.logging.otel.android.OtelPlatformProvider$onesignalId$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                OtelIdResolver otelIdResolver;
                otelIdResolver = OtelPlatformProvider.this.idResolver;
                return otelIdResolver.resolveOnesignalId();
            }
        });
        this.pushSubscriptionId = LazyKt.lazy(new Function0<String>() { // from class: com.onesignal.debug.internal.logging.otel.android.OtelPlatformProvider$pushSubscriptionId$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                OtelIdResolver otelIdResolver;
                otelIdResolver = OtelPlatformProvider.this.idResolver;
                return otelIdResolver.resolvePushSubscriptionId();
            }
        });
        this.crashStoragePath = LazyKt.lazy(new Function0<String>() { // from class: com.onesignal.debug.internal.logging.otel.android.OtelPlatformProvider$crashStoragePath$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                String crashStoragePath = OtelPlatformProviderConfig.this.getCrashStoragePath();
                Logging.info$default("OneSignal: Crash logs stored at: " + crashStoragePath, null, 2, null);
                return crashStoragePath;
            }
        });
        this.minFileAgeForReadMillis = 5000L;
        this.isRemoteLoggingEnabled = LazyKt.lazy(new Function0<Boolean>() { // from class: com.onesignal.debug.internal.logging.otel.android.OtelPlatformProvider$isRemoteLoggingEnabled$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                OtelIdResolver otelIdResolver;
                otelIdResolver = OtelPlatformProvider.this.idResolver;
                return Boolean.valueOf(otelIdResolver.resolveRemoteLoggingEnabled());
            }
        });
        this.remoteLogLevel = LazyKt.lazy(new Function0<String>() { // from class: com.onesignal.debug.internal.logging.otel.android.OtelPlatformProvider$remoteLogLevel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                OtelIdResolver otelIdResolver;
                try {
                    otelIdResolver = OtelPlatformProvider.this.idResolver;
                    LogLevel resolveRemoteLogLevel = otelIdResolver.resolveRemoteLogLevel();
                    if (resolveRemoteLogLevel != null) {
                        return resolveRemoteLogLevel.name();
                    }
                    return null;
                } catch (Exception unused) {
                    return null;
                }
            }
        });
        this.apiBaseUrl = OneSignalService.ONESIGNAL_API_BASE_URL;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getAppPackageId() {
        return this.appPackageId;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getAppVersion() {
        return this.appVersion;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public Object getInstallId(Continuation<? super String> continuation) {
        return this.idResolver.resolveInstallId();
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getSdkBase() {
        return this.sdkBase;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getSdkBaseVersion() {
        return this.sdkBaseVersion;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getDeviceModel() {
        return this.deviceModel;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getOsName() {
        return this.osName;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getOsVersion() {
        return this.osVersion;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getOsBuildId() {
        return this.osBuildId;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getSdkWrapper() {
        return this.sdkWrapper;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getSdkWrapperVersion() {
        return this.sdkWrapperVersion;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getKotlinVersion() {
        return this.kotlinVersion;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getSwiftVersion() {
        return this.swiftVersion;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public Map<String, String> getAdditionalVersionAttributes() {
        return this.additionalVersionAttributes;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public List<String> getEnabledFeatureFlags() {
        try {
            return this.featureManagerProvider.invoke().enabledFeatureKeys();
        } catch (Throwable unused) {
            return CollectionsKt.emptyList();
        }
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getAppId() {
        return (String) this.appId.getValue();
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getOnesignalId() {
        return (String) this.onesignalId.getValue();
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getPushSubscriptionId() {
        return (String) this.pushSubscriptionId.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
    
        if (r5.intValue() == 200) goto L44;
     */
    @Override // com.onesignal.otel.IOtelPlatformProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getAppState() {
        /*
            r8 = this;
            java.lang.String r0 = "unknown"
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r8.getIsInForeground     // Catch: java.lang.Exception -> L7d
            java.lang.String r2 = "foreground"
            java.lang.String r3 = "background"
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r1.invoke()     // Catch: java.lang.Exception -> L7d
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L7d
            if (r1 == 0) goto L1a
            boolean r0 = r1.booleanValue()     // Catch: java.lang.Exception -> L7d
            if (r0 == 0) goto L7b
            goto L7c
        L1a:
            r1 = r8
            com.onesignal.debug.internal.logging.otel.android.OtelPlatformProvider r1 = (com.onesignal.debug.internal.logging.otel.android.OtelPlatformProvider) r1     // Catch: java.lang.Exception -> L7d
            android.content.Context r1 = r8.context     // Catch: java.lang.Exception -> L7d
            if (r1 == 0) goto L7d
            java.lang.String r4 = "activity"
            java.lang.Object r1 = r1.getSystemService(r4)     // Catch: java.lang.Exception -> L7d
            boolean r4 = r1 instanceof android.app.ActivityManager     // Catch: java.lang.Exception -> L7d
            r5 = 0
            if (r4 == 0) goto L2f
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: java.lang.Exception -> L7d
            goto L30
        L2f:
            r1 = r5
        L30:
            if (r1 == 0) goto L37
            java.util.List r1 = r1.getRunningAppProcesses()     // Catch: java.lang.Exception -> L7d
            goto L38
        L37:
            r1 = r5
        L38:
            if (r1 == 0) goto L5a
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Exception -> L7d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L7d
        L40:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Exception -> L7d
            if (r4 == 0) goto L56
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Exception -> L7d
            r6 = r4
            android.app.ActivityManager$RunningAppProcessInfo r6 = (android.app.ActivityManager.RunningAppProcessInfo) r6     // Catch: java.lang.Exception -> L7d
            int r6 = r6.pid     // Catch: java.lang.Exception -> L7d
            int r7 = android.os.Process.myPid()     // Catch: java.lang.Exception -> L7d
            if (r6 != r7) goto L40
            goto L57
        L56:
            r4 = r5
        L57:
            android.app.ActivityManager$RunningAppProcessInfo r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4     // Catch: java.lang.Exception -> L7d
            goto L5b
        L5a:
            r4 = r5
        L5b:
            if (r4 == 0) goto L63
            int r1 = r4.importance     // Catch: java.lang.Exception -> L7d
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L7d
        L63:
            if (r5 != 0) goto L66
            goto L6f
        L66:
            int r1 = r5.intValue()     // Catch: java.lang.Exception -> L7d
            r4 = 100
            if (r1 != r4) goto L6f
            goto L7c
        L6f:
            if (r5 != 0) goto L72
            goto L7b
        L72:
            int r0 = r5.intValue()     // Catch: java.lang.Exception -> L7d
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L7b
            goto L7c
        L7b:
            r2 = r3
        L7c:
            r0 = r2
        L7d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.debug.internal.logging.otel.android.OtelPlatformProvider.getAppState():java.lang.String");
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public long getProcessUptime() {
        return SystemClock.uptimeMillis() - Process.getStartUptimeMillis();
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getCurrentThreadName() {
        String name = Thread.currentThread().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getCrashStoragePath() {
        return (String) this.crashStoragePath.getValue();
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public long getMinFileAgeForReadMillis() {
        return this.minFileAgeForReadMillis;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public boolean isRemoteLoggingEnabled() {
        return ((Boolean) this.isRemoteLoggingEnabled.getValue()).booleanValue();
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getRemoteLogLevel() {
        return (String) this.remoteLogLevel.getValue();
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    /* renamed from: isOtelExporterLoggingEnabled, reason: from getter */
    public boolean getIsOtelExporterLoggingEnabled() {
        return this.isOtelExporterLoggingEnabled;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getAppIdForHeaders() {
        String appId = getAppId();
        return appId == null ? "" : appId;
    }

    @Override // com.onesignal.otel.IOtelPlatformProvider
    public String getApiBaseUrl() {
        return this.apiBaseUrl;
    }
}
