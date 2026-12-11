package com.onesignal.debug.internal.logging.logger.android;

import com.onesignal.core.BuildConfig;
import com.onesignal.logger.ILoggerPlatformProvider;
import com.onesignal.otel.IOtelPlatformProvider;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoggerPlatformProviderAdapter.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001d\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010E\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010FR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0014\u0010\u0015\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\fR\u0014\u0010\u0017\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\fR\u0014\u0010\u0019\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\fR\u0014\u0010\u001d\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010%R\u0014\u0010&\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010%R\u0016\u0010'\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\fR\u0014\u0010)\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0016\u0010-\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\fR\u0014\u0010/\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\fR\u0014\u00101\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\fR\u0014\u00103\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\fR\u0014\u00105\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010,R\u0016\u00107\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\fR\u0016\u00109\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\fR\u0014\u0010;\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\fR\u0014\u0010=\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\fR\u0016\u0010?\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\fR\u0016\u0010A\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\fR\u0016\u0010C\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\f¨\u0006G"}, d2 = {"Lcom/onesignal/debug/internal/logging/logger/android/LoggerPlatformProviderAdapter;", "Lcom/onesignal/logger/ILoggerPlatformProvider;", "delegate", "Lcom/onesignal/otel/IOtelPlatformProvider;", "(Lcom/onesignal/otel/IOtelPlatformProvider;)V", "additionalVersionAttributes", "", "", "getAdditionalVersionAttributes", "()Ljava/util/Map;", "apiBaseUrl", "getApiBaseUrl", "()Ljava/lang/String;", "appId", "getAppId", "appIdForHeaders", "getAppIdForHeaders", "appPackageId", "getAppPackageId", "appState", "getAppState", "appVersion", "getAppVersion", "crashStoragePath", "getCrashStoragePath", "currentThreadName", "getCurrentThreadName", "deviceManufacturer", "getDeviceManufacturer", "deviceModel", "getDeviceModel", "enabledFeatureFlags", "", "getEnabledFeatureFlags", "()Ljava/util/List;", "isExporterLoggingEnabled", "", "()Z", "isRemoteLoggingEnabled", "kotlinVersion", "getKotlinVersion", "minFileAgeForReadMillis", "", "getMinFileAgeForReadMillis", "()J", "onesignalId", "getOnesignalId", "osBuildId", "getOsBuildId", "osName", "getOsName", "osVersion", "getOsVersion", "processUptime", "getProcessUptime", "pushSubscriptionId", "getPushSubscriptionId", "remoteLogLevel", "getRemoteLogLevel", "sdkBase", "getSdkBase", "sdkBaseVersion", "getSdkBaseVersion", "sdkWrapper", "getSdkWrapper", "sdkWrapperVersion", "getSdkWrapperVersion", "swiftVersion", "getSwiftVersion", "getInstallId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LoggerPlatformProviderAdapter implements ILoggerPlatformProvider {
    private final IOtelPlatformProvider delegate;

    public LoggerPlatformProviderAdapter(IOtelPlatformProvider delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public Object getInstallId(Continuation<? super String> continuation) {
        return this.delegate.getInstallId(continuation);
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getSdkBase() {
        return this.delegate.getSdkBase();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getSdkBaseVersion() {
        return this.delegate.getSdkBaseVersion();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getAppPackageId() {
        return this.delegate.getAppPackageId();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getAppVersion() {
        return this.delegate.getAppVersion();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getDeviceManufacturer() {
        return this.delegate.getDeviceManufacturer();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getDeviceModel() {
        return this.delegate.getDeviceModel();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getOsName() {
        return this.delegate.getOsName();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getOsVersion() {
        return this.delegate.getOsVersion();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getOsBuildId() {
        return this.delegate.getOsBuildId();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getSdkWrapper() {
        return this.delegate.getSdkWrapper();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getSdkWrapperVersion() {
        return this.delegate.getSdkWrapperVersion();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getKotlinVersion() {
        return this.delegate.getKotlinVersion();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getSwiftVersion() {
        return this.delegate.getSwiftVersion();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public Map<String, String> getAdditionalVersionAttributes() {
        return this.delegate.getAdditionalVersionAttributes();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public List<String> getEnabledFeatureFlags() {
        return this.delegate.getEnabledFeatureFlags();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getAppId() {
        return this.delegate.getAppId();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getOnesignalId() {
        return this.delegate.getOnesignalId();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getPushSubscriptionId() {
        return this.delegate.getPushSubscriptionId();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getAppState() {
        return this.delegate.getAppState();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public long getProcessUptime() {
        return this.delegate.getProcessUptime();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getCurrentThreadName() {
        return this.delegate.getCurrentThreadName();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getCrashStoragePath() {
        return this.delegate.getCrashStoragePath();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public long getMinFileAgeForReadMillis() {
        return this.delegate.getMinFileAgeForReadMillis();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public boolean isRemoteLoggingEnabled() {
        return this.delegate.isRemoteLoggingEnabled();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getRemoteLogLevel() {
        return this.delegate.getRemoteLogLevel();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public boolean isExporterLoggingEnabled() {
        return this.delegate.isOtelExporterLoggingEnabled();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getAppIdForHeaders() {
        return this.delegate.getAppIdForHeaders();
    }

    @Override // com.onesignal.logger.ILoggerPlatformProvider
    public String getApiBaseUrl() {
        return this.delegate.getApiBaseUrl();
    }
}
