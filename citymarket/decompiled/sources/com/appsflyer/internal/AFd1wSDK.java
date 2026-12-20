package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFc1gSDK.AnonymousClass1;

/* loaded from: classes.dex */
public final class AFd1wSDK extends AFc1eSDK<Boolean> {
    private static volatile boolean afDebugLog = false;
    private final AFb1aSDK afErrorLog;
    private final AFa1mSDK afInfoLog;
    private final AFc1gSDK afRDLog;

    public AFd1wSDK(AFb1aSDK aFb1aSDK) {
        super(AFc1fSDK.LOAD_CACHE, new AFc1fSDK[0], "LoadCachedRequests");
        this.afInfoLog = aFb1aSDK.afErrorLogForExcManagerOnly();
        this.afRDLog = aFb1aSDK.afDebugLog();
        this.afErrorLog = aFb1aSDK;
    }

    public static boolean AFLogger() {
        return afDebugLog;
    }

    @Override // com.appsflyer.internal.AFc1eSDK
    public final long AFInAppEventParameterName() {
        return 30000L;
    }

    @Override // com.appsflyer.internal.AFc1eSDK
    public final AFc1lSDK AFKeystoreWrapper() {
        for (AFa1bSDK aFa1bSDK : this.afInfoLog.AFInAppEventParameterName()) {
            StringBuilder sb2 = new StringBuilder("CACHE: resending request: ");
            sb2.append(aFa1bSDK.values);
            AFLogger.afInfoLog(sb2.toString());
            try {
                long currentTimeMillis = System.currentTimeMillis();
                long parseLong = Long.parseLong(aFa1bSDK.AFKeystoreWrapper, 10);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(aFa1bSDK.values);
                sb3.append("&isCachedRequest=true&timeincache=");
                sb3.append((currentTimeMillis - parseLong) / 1000);
                AFe1rSDK aFe1rSDK = new AFe1rSDK(sb3.toString(), aFa1bSDK.valueOf(), aFa1bSDK.AFKeystoreWrapper, aFa1bSDK.AFInAppEventParameterName);
                AFc1gSDK aFc1gSDK = this.afRDLog;
                aFc1gSDK.valueOf.execute(aFc1gSDK.new AnonymousClass1(new AFd1qSDK(aFe1rSDK, this.afErrorLog)));
            } catch (Exception e10) {
                AFLogger.afErrorLog("QUEUE: Failed to resend cached request", e10);
            }
        }
        afDebugLog = true;
        return AFc1lSDK.SUCCESS;
    }

    @Override // com.appsflyer.internal.AFc1eSDK
    public final boolean valueOf() {
        return false;
    }
}
