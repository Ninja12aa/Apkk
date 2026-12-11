package com.onesignal.logger;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;

/* compiled from: ILoggerPlatformProvider.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001d\bf\u0018\u00002\u00020\u0001J\u000e\u0010B\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010CR \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0012\u0010\u000e\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0012\u0010\u0010\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0012\u0010\u0012\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR\u0012\u0010\u0014\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0012\u0010\u0016\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\tR\u0012\u0010\u0018\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\tR\u0012\u0010\u001a\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0012\u0010 \u001a\u00020!X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\"R\u0012\u0010#\u001a\u00020!X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\"R\u0016\u0010$\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\tR\u0012\u0010&\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\tR\u0012\u0010,\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\tR\u0012\u0010.\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\tR\u0012\u00100\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\tR\u0012\u00102\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010)R\u0014\u00104\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\tR\u0014\u00106\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\tR\u0012\u00108\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\tR\u0012\u0010:\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\tR\u0014\u0010<\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\tR\u0014\u0010>\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\tR\u0016\u0010@\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\t¨\u0006D"}, d2 = {"Lcom/onesignal/logger/ILoggerPlatformProvider;", "", "additionalVersionAttributes", "", "", "getAdditionalVersionAttributes", "()Ljava/util/Map;", "apiBaseUrl", "getApiBaseUrl", "()Ljava/lang/String;", "appId", "getAppId", "appIdForHeaders", "getAppIdForHeaders", "appPackageId", "getAppPackageId", "appState", "getAppState", "appVersion", "getAppVersion", "crashStoragePath", "getCrashStoragePath", "currentThreadName", "getCurrentThreadName", "deviceManufacturer", "getDeviceManufacturer", "deviceModel", "getDeviceModel", "enabledFeatureFlags", "", "getEnabledFeatureFlags", "()Ljava/util/List;", "isExporterLoggingEnabled", "", "()Z", "isRemoteLoggingEnabled", "kotlinVersion", "getKotlinVersion", "minFileAgeForReadMillis", "", "getMinFileAgeForReadMillis", "()J", "onesignalId", "getOnesignalId", "osBuildId", "getOsBuildId", "osName", "getOsName", "osVersion", "getOsVersion", "processUptime", "getProcessUptime", "pushSubscriptionId", "getPushSubscriptionId", "remoteLogLevel", "getRemoteLogLevel", "sdkBase", "getSdkBase", "sdkBaseVersion", "getSdkBaseVersion", "sdkWrapper", "getSdkWrapper", "sdkWrapperVersion", "getSdkWrapperVersion", "swiftVersion", "getSwiftVersion", "getInstallId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ILoggerPlatformProvider {
    Map<String, String> getAdditionalVersionAttributes();

    String getApiBaseUrl();

    String getAppId();

    String getAppIdForHeaders();

    String getAppPackageId();

    String getAppState();

    String getAppVersion();

    String getCrashStoragePath();

    String getCurrentThreadName();

    String getDeviceManufacturer();

    String getDeviceModel();

    List<String> getEnabledFeatureFlags();

    Object getInstallId(Continuation<? super String> continuation) throws Exception;

    String getKotlinVersion();

    long getMinFileAgeForReadMillis();

    String getOnesignalId();

    String getOsBuildId();

    String getOsName();

    String getOsVersion();

    long getProcessUptime();

    String getPushSubscriptionId();

    String getRemoteLogLevel();

    String getSdkBase();

    String getSdkBaseVersion();

    String getSdkWrapper();

    String getSdkWrapperVersion();

    String getSwiftVersion();

    boolean isExporterLoggingEnabled();

    boolean isRemoteLoggingEnabled();

    /* compiled from: ILoggerPlatformProvider.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String getKotlinVersion(ILoggerPlatformProvider iLoggerPlatformProvider) {
            return null;
        }

        public static String getSwiftVersion(ILoggerPlatformProvider iLoggerPlatformProvider) {
            return null;
        }

        public static Map<String, String> getAdditionalVersionAttributes(ILoggerPlatformProvider iLoggerPlatformProvider) {
            return MapsKt.emptyMap();
        }

        public static List<String> getEnabledFeatureFlags(ILoggerPlatformProvider iLoggerPlatformProvider) {
            return CollectionsKt.emptyList();
        }
    }
}
