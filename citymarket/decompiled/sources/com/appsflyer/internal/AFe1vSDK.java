package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkResult;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFe1vSDK {
    public final Map<String, Object> AFInAppEventParameterName;
    public long AFInAppEventType;
    public final AFd1mSDK AFKeystoreWrapper;
    public long AFLogger;
    public final long[] afDebugLog;
    public final long[] afErrorLog;
    public long afInfoLog;
    public final long[] afRDLog;
    public long afWarnLog;
    public long getLevel;
    public final Map<String, Object> valueOf;
    public final Map<String, Object> values;

    public AFe1vSDK(AFd1mSDK aFd1mSDK) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.valueOf = concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        this.AFInAppEventParameterName = concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        this.values = concurrentHashMap3;
        this.AFInAppEventType = 0L;
        this.afInfoLog = 0L;
        this.afRDLog = new long[2];
        this.afErrorLog = new long[2];
        this.afDebugLog = new long[2];
        this.AFLogger = 0L;
        this.getLevel = 0L;
        this.AFKeystoreWrapper = aFd1mSDK;
        concurrentHashMap.putAll(AFInAppEventType("first_launch"));
        concurrentHashMap2.putAll(AFInAppEventType("ddl"));
        concurrentHashMap3.putAll(AFInAppEventType("gcd"));
        this.afWarnLog = aFd1mSDK.valueOf("prev_session_dur");
    }

    private Map<String, Object> AFInAppEventType(String str) {
        Map<String, Object> emptyMap = Collections.emptyMap();
        String AFKeystoreWrapper = this.AFKeystoreWrapper.AFKeystoreWrapper(str, (String) null);
        if (AFKeystoreWrapper == null) {
            return emptyMap;
        }
        try {
            return AFa1mSDK.AFKeystoreWrapper(new JSONObject(AFKeystoreWrapper));
        } catch (Exception e10) {
            AFLogger.afErrorLog("Error while parsing cached json data", e10, true);
            return emptyMap;
        }
    }

    public final void AFInAppEventParameterName(DeepLinkResult deepLinkResult, long j10) {
        this.AFInAppEventParameterName.put("status", deepLinkResult.getStatus().toString());
        this.AFInAppEventParameterName.put("timeout_value", Long.valueOf(j10));
        this.AFKeystoreWrapper.values("ddl", new JSONObject(this.AFInAppEventParameterName).toString());
    }

    public final void valueOf(int i10) {
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = this.getLevel;
        if (j10 != 0) {
            this.values.put("net", Long.valueOf(currentTimeMillis - j10));
        } else {
            AFLogger.afInfoLog("Metrics: gcdStart ts is missing");
        }
        this.values.put("retries", Integer.valueOf(i10));
        this.AFKeystoreWrapper.values("gcd", new JSONObject(this.values).toString());
    }

    public final void values(int i10) {
        long currentTimeMillis = System.currentTimeMillis();
        this.AFLogger = currentTimeMillis;
        if (i10 == 1) {
            long j10 = this.afInfoLog;
            if (j10 == 0) {
                AFLogger.afInfoLog("Metrics: fg ts is missing");
                return;
            }
            this.valueOf.put("from_fg", Long.valueOf(currentTimeMillis - j10));
            this.AFKeystoreWrapper.values("first_launch", new JSONObject(this.valueOf).toString());
        }
    }

    public final void AFInAppEventParameterName(AFe1xSDK aFe1xSDK) {
        if (valueOf()) {
            this.valueOf.put("start_with", aFe1xSDK.toString());
            this.AFKeystoreWrapper.values("first_launch", new JSONObject(this.valueOf).toString());
        }
    }

    public final void AFInAppEventType() {
        this.afInfoLog = System.currentTimeMillis();
        if (valueOf()) {
            long j10 = this.AFInAppEventType;
            if (j10 == 0) {
                AFLogger.afInfoLog("Metrics: init ts is missing");
                return;
            }
            this.valueOf.put("init_to_fg", Long.valueOf(this.afInfoLog - j10));
            this.AFKeystoreWrapper.values("first_launch", new JSONObject(this.valueOf).toString());
        }
    }

    public final boolean valueOf() {
        return this.AFKeystoreWrapper.AFInAppEventType("appsFlyerCount") == 0;
    }
}
