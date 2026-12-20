package com.appsflyer.internal;

import android.net.TrafficStats;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class AFc1eSDK<Result> implements Comparable<AFc1eSDK<?>>, Callable<AFc1lSDK> {
    private static final AtomicInteger afInfoLog = new AtomicInteger();
    public final AFc1fSDK AFInAppEventParameterName;
    public final Set<AFc1fSDK> AFInAppEventType;
    public AFc1lSDK AFKeystoreWrapper;
    private final String AFLogger;
    private final int afDebugLog;
    private boolean afErrorLog;
    private Throwable afRDLog;
    public volatile int valueOf;
    public final Set<AFc1fSDK> values;

    public AFc1eSDK(AFc1fSDK aFc1fSDK, AFc1fSDK[] aFc1fSDKArr, String str) {
        HashSet hashSet = new HashSet();
        this.values = hashSet;
        this.AFInAppEventType = new HashSet();
        int incrementAndGet = afInfoLog.incrementAndGet();
        this.afDebugLog = incrementAndGet;
        this.afErrorLog = false;
        this.valueOf = 0;
        this.AFInAppEventParameterName = aFc1fSDK;
        Collections.addAll(hashSet, aFc1fSDKArr);
        if (str != null) {
            this.AFLogger = str;
        } else {
            this.AFLogger = String.valueOf(incrementAndGet);
        }
    }

    protected abstract long AFInAppEventParameterName();

    @Override // java.lang.Comparable
    /* renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AFc1eSDK<?> aFc1eSDK) {
        int i10 = this.AFInAppEventParameterName.onInstallConversionDataLoadedNative - aFc1eSDK.AFInAppEventParameterName.onInstallConversionDataLoadedNative;
        if (i10 != 0) {
            return i10;
        }
        if (this.AFLogger.equals(aFc1eSDK.AFLogger)) {
            return 0;
        }
        return this.afDebugLog - aFc1eSDK.afDebugLog;
    }

    protected abstract AFc1lSDK AFKeystoreWrapper();

    protected final boolean afDebugLog() {
        return this.afErrorLog;
    }

    public final Throwable afErrorLog() {
        return this.afRDLog;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: afRDLog, reason: merged with bridge method [inline-methods] */
    public final AFc1lSDK call() {
        TrafficStats.setThreadStatsTag("AppsFlyer".hashCode());
        this.AFKeystoreWrapper = null;
        this.afRDLog = null;
        this.valueOf++;
        try {
            AFc1lSDK AFKeystoreWrapper = AFKeystoreWrapper();
            this.AFKeystoreWrapper = AFKeystoreWrapper;
            return AFKeystoreWrapper;
        } finally {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AFc1eSDK aFc1eSDK = (AFc1eSDK) obj;
        if (this.AFInAppEventParameterName != aFc1eSDK.AFInAppEventParameterName) {
            return false;
        }
        return this.AFLogger.equals(aFc1eSDK.AFLogger);
    }

    public final int hashCode() {
        return (this.AFInAppEventParameterName.hashCode() * 31) + this.AFLogger.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.AFInAppEventParameterName);
        sb2.append("-");
        sb2.append(this.AFLogger);
        String obj = sb2.toString();
        if (String.valueOf(this.afDebugLog).equals(this.AFLogger)) {
            return obj;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(obj);
        sb3.append("-");
        sb3.append(this.afDebugLog);
        return sb3.toString();
    }

    protected abstract boolean valueOf();

    public void values() {
        this.afErrorLog = true;
    }

    protected void AFInAppEventType() {
    }

    protected void values(Throwable th) {
    }
}
