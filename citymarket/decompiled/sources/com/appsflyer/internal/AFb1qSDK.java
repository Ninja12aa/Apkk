package com.appsflyer.internal;

/* loaded from: classes.dex */
public final class AFb1qSDK {
    public long AFInAppEventParameterName;
    public String AFInAppEventType;
    public String AFKeystoreWrapper;
    public AFe1gSDK afDebugLog;
    public Throwable afInfoLog;
    public String afRDLog;
    public long valueOf;
    public int values;

    public AFb1qSDK() {
    }

    public AFb1qSDK(String str, String str2, long j10, long j11, int i10, AFe1gSDK aFe1gSDK, String str3, Throwable th) {
        this.AFKeystoreWrapper = str;
        this.AFInAppEventType = str2;
        this.AFInAppEventParameterName = j10;
        this.valueOf = j11;
        this.values = i10;
        this.afDebugLog = aFe1gSDK;
        this.afRDLog = str3;
        this.afInfoLog = th;
    }

    public static boolean values(String str) {
        return str == null || str.length() == 0;
    }
}
