package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.google.android.gms.common.ConnectionResult;
import java.io.IOException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class AFd1kSDK extends AFc1eSDK<AFd1jSDK> {
    private final AFd1iSDK AFLogger;
    private final AFd1eSDK AFLogger$LogLevel;
    private final AFd1gSDK AFVersionDeclaration;
    public AFd1jSDK afDebugLog;
    public AFb1qSDK afErrorLog;
    private final String afErrorLogForExcManagerOnly;
    public final AFd1mSDK afInfoLog;
    private final AFc1ySDK afRDLog;
    private final AFc1vSDK afWarnLog;
    private final AFd1fSDK getLevel;

    public AFd1kSDK(AFd1iSDK aFd1iSDK, AFc1ySDK aFc1ySDK, AFd1fSDK aFd1fSDK, AFd1eSDK aFd1eSDK, AFc1vSDK aFc1vSDK, AFd1gSDK aFd1gSDK, String str, AFd1mSDK aFd1mSDK) {
        super(AFc1fSDK.RC_CDN, new AFc1fSDK[0], "UpdateRemoteConfiguration");
        this.afDebugLog = null;
        this.AFLogger = aFd1iSDK;
        this.afRDLog = aFc1ySDK;
        this.getLevel = aFd1fSDK;
        this.AFLogger$LogLevel = aFd1eSDK;
        this.afWarnLog = aFc1vSDK;
        this.AFVersionDeclaration = aFd1gSDK;
        this.afErrorLogForExcManagerOnly = str;
        this.afInfoLog = aFd1mSDK;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AFd1jSDK AFLogger() {
        String str;
        long currentTimeMillis = System.currentTimeMillis();
        String str2 = this.afErrorLogForExcManagerOnly;
        String str3 = this.getLevel.AFInAppEventType;
        if (str3 == null || str3.trim().length() == 0) {
            AFLogger.afWarnLog("CFG: Dev key is not set, SDK is not started.");
        } else {
            if (str2 != null) {
                str = AFb1vSDK.AFInAppEventType(AFb1vSDK.AFInAppEventType("appsflyersdk.com", str2, this.afRDLog.AFInAppEventParameterName.valueOf.getPackageName()), str3);
                if (str != null) {
                    AFLogger.afRDLog("CFG: can't create CDN token, skipping fetch config");
                    return AFd1jSDK.FAILURE;
                }
                try {
                    if (!this.AFVersionDeclaration.values()) {
                        AFLogger.afDebugLog("CFG: active config is valid, skipping fetch");
                        return AFd1jSDK.USE_CACHED;
                    }
                    AFLogger.afInfoLog("CFG: Cached config is expired, updating...");
                    AFc1iSDK<AFb1oSDK> AFInAppEventType = this.afWarnLog.AFInAppEventParameterName(this.AFVersionDeclaration.AFInAppEventType(), this.AFVersionDeclaration.AFInAppEventParameterName(), str, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED).AFInAppEventType();
                    if (!AFInAppEventType.isSuccessful()) {
                        AFInAppEventParameterName(str, currentTimeMillis, null, null, AFInAppEventType);
                        StringBuilder sb2 = new StringBuilder("CFG: failed to fetch remote config from CDN with status code: ");
                        sb2.append(AFInAppEventType.getStatusCode());
                        AFLogger.afWarnLog(sb2.toString());
                        return AFd1jSDK.FAILURE;
                    }
                    AFb1oSDK body = AFInAppEventType.getBody();
                    String AFInAppEventParameterName = AFInAppEventType.AFInAppEventParameterName("x-amz-meta-af-auth-v1");
                    String AFInAppEventParameterName2 = AFInAppEventType.AFInAppEventParameterName("CF-Cache-Status");
                    String str4 = this.getLevel.AFInAppEventType;
                    if (str4 != null && str4.trim().length() != 0) {
                        AFb1kSDK valueOf = this.AFLogger.valueOf(body, AFInAppEventParameterName, str, str4);
                        if (!valueOf.values()) {
                            AFInAppEventParameterName(str, currentTimeMillis, valueOf.AFInAppEventParameterName, AFInAppEventParameterName2, AFInAppEventType);
                            AFLogger.afWarnLog("CFG: fetched config is not valid (MITM?) refuse to use it.");
                            return AFd1jSDK.FAILURE;
                        }
                        long valueOf2 = this.AFVersionDeclaration.valueOf();
                        StringBuilder sb3 = new StringBuilder("CFG: using max-age fallback: ");
                        sb3.append(valueOf2);
                        sb3.append(" seconds");
                        AFLogger.afRDLog(sb3.toString());
                        long currentTimeMillis2 = System.currentTimeMillis();
                        AFd1eSDK aFd1eSDK = this.AFLogger$LogLevel;
                        aFd1eSDK.values.values("af_remote_config", Base64.encodeToString(body.AFInAppEventType.getBytes(AFd1eSDK.valueOf), 2));
                        aFd1eSDK.values.valueOf("af_rc_timestamp", currentTimeMillis2);
                        aFd1eSDK.values.valueOf("af_rc_max_age", valueOf2);
                        aFd1eSDK.AFInAppEventType = body;
                        aFd1eSDK.AFKeystoreWrapper = currentTimeMillis2;
                        aFd1eSDK.AFInAppEventParameterName = valueOf2;
                        StringBuilder sb4 = new StringBuilder("CFG: Config successfully updated, timeToLive: ");
                        sb4.append(valueOf2);
                        sb4.append(" seconds");
                        AFLogger.afDebugLog(sb4.toString());
                        AFInAppEventParameterName(str, currentTimeMillis, valueOf.AFInAppEventParameterName, AFInAppEventParameterName2, AFInAppEventType);
                        return AFd1jSDK.SUCCESS;
                    }
                    AFLogger.afWarnLog("CFG: Dev key is not set, SDK is not started.");
                    return AFd1jSDK.FAILURE;
                } catch (IOException e10) {
                    StringBuilder sb5 = new StringBuilder("CFG: failed to fetch remote config: ");
                    sb5.append(e10.getMessage());
                    AFLogger.afErrorLog(sb5.toString(), e10, true, false, false);
                    AFKeystoreWrapper(str, currentTimeMillis, e10 instanceof ParsingException ? ((ParsingException) e10).getRawResponse() : null, null, null, null, e10);
                    if (e10.getCause() instanceof InterruptedIOException) {
                        throw ((InterruptedIOException) e10.getCause());
                    }
                    return AFd1jSDK.FAILURE;
                } catch (Throwable th) {
                    StringBuilder sb6 = new StringBuilder("CFG: failed to update remote config: ");
                    sb6.append(th.getMessage());
                    AFLogger.afErrorLog(sb6.toString(), th, true, false, false);
                    AFKeystoreWrapper(str, currentTimeMillis, null, null, null, null, th);
                    if (th.getCause() instanceof InterruptedException) {
                        throw ((InterruptedException) th.getCause());
                    }
                    return AFd1jSDK.FAILURE;
                }
            }
            AFLogger.afWarnLog("CFG: Can't create CDN token, domain or version is not provided.");
        }
        str = null;
        if (str != null) {
        }
    }

    @Override // com.appsflyer.internal.AFc1eSDK
    public final long AFInAppEventParameterName() {
        return 1500L;
    }

    @Override // com.appsflyer.internal.AFc1eSDK
    public final AFc1lSDK AFKeystoreWrapper() {
        try {
            AFd1jSDK AFLogger = AFLogger();
            this.afDebugLog = AFLogger;
            return AFLogger == AFd1jSDK.FAILURE ? AFc1lSDK.FAILURE : AFc1lSDK.SUCCESS;
        } catch (InterruptedIOException | InterruptedException e10) {
            AFLogger.afErrorLogForExcManagerOnly("RC update config failed", e10);
            this.afDebugLog = AFd1jSDK.FAILURE;
            return AFc1lSDK.TIMEOUT;
        }
    }

    @Override // com.appsflyer.internal.AFc1eSDK
    public final boolean valueOf() {
        return false;
    }

    private void AFInAppEventParameterName(String str, long j10, AFe1gSDK aFe1gSDK, String str2, AFc1iSDK<AFb1oSDK> aFc1iSDK) {
        AFKeystoreWrapper(str, j10, aFc1iSDK, aFc1iSDK != null ? aFc1iSDK.getBody() : null, aFe1gSDK, str2 != null ? str2 : null, null);
    }

    private void AFKeystoreWrapper(String str, long j10, AFc1iSDK<?> aFc1iSDK, AFb1oSDK aFb1oSDK, AFe1gSDK aFe1gSDK, String str2, Throwable th) {
        long j11;
        int i10;
        Throwable th2;
        long j12;
        if (aFc1iSDK != null) {
            j11 = aFc1iSDK.AFInAppEventParameterName.AFInAppEventParameterName;
            i10 = aFc1iSDK.getStatusCode();
        } else {
            j11 = 0;
            i10 = 0;
        }
        if (th instanceof HttpException) {
            th2 = th.getCause();
            j12 = ((HttpException) th).getMetrics().AFInAppEventParameterName;
        } else {
            th2 = th;
            j12 = j11;
        }
        this.afErrorLog = new AFb1qSDK(aFb1oSDK != null ? aFb1oSDK.values : null, str, j12, System.currentTimeMillis() - j10, i10, aFe1gSDK, str2, th2);
    }
}
