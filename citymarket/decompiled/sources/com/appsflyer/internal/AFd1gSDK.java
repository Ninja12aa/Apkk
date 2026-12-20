package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class AFd1gSDK {
    private static final long values = TimeUnit.HOURS.toSeconds(24);
    private final AFd1eSDK AFInAppEventType;
    private final AFc1ySDK valueOf;

    public AFd1gSDK(AFc1ySDK aFc1ySDK, AFd1eSDK aFd1eSDK) {
        this.valueOf = aFc1ySDK;
        this.AFInAppEventType = aFd1eSDK;
    }

    public final boolean AFInAppEventParameterName() {
        return Boolean.parseBoolean(this.valueOf.AFInAppEventType("com.appsflyer.rc.staging"));
    }

    public final boolean AFInAppEventType() {
        return Boolean.parseBoolean(this.valueOf.AFInAppEventType("com.appsflyer.rc.sandbox"));
    }

    public final long valueOf() {
        String AFInAppEventType = this.valueOf.AFInAppEventType("com.appsflyer.rc.cache.max-age-fallback");
        if (AFInAppEventType == null) {
            return values;
        }
        try {
            return Long.parseLong(AFInAppEventType);
        } catch (NumberFormatException e10) {
            StringBuilder sb2 = new StringBuilder("Can't read maxAgeFallback from Manifest: ");
            sb2.append(e10.getMessage());
            AFLogger.afErrorLog(sb2.toString(), e10);
            return values;
        }
    }

    public final boolean values() {
        if (this.AFInAppEventType.AFInAppEventType == null) {
            AFLogger.afInfoLog("CFG: active config is missing - fetching from CDN");
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        AFd1eSDK aFd1eSDK = this.AFInAppEventType;
        return currentTimeMillis - aFd1eSDK.AFKeystoreWrapper > TimeUnit.SECONDS.toMillis(aFd1eSDK.AFInAppEventParameterName);
    }
}
