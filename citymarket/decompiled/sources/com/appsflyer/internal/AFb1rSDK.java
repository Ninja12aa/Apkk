package com.appsflyer.internal;

import com.appsflyer.AFLogger;

/* loaded from: classes.dex */
public final class AFb1rSDK {
    private static String AFInAppEventType;
    private static String valueOf;
    final long AFInAppEventParameterName;
    private final boolean AFKeystoreWrapper;
    final String values;

    public AFb1rSDK() {
    }

    public AFb1rSDK(String str, long j10, boolean z10) {
        this.values = str;
        this.AFInAppEventParameterName = j10;
        this.AFKeystoreWrapper = z10;
    }

    public static void AFInAppEventType(String str) {
        if (valueOf == null) {
            values(AFb1zSDK.AFInAppEventType().valueOf().AFLogger$LogLevel().AFInAppEventType);
        }
        String str2 = valueOf;
        if (str2 != null) {
            AFLogger.afInfoLog(str.replace(str2, AFInAppEventType));
        }
    }

    static void values(String str) {
        valueOf = str;
        if (str == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (i10 == 0 || i10 == str.length() - 1) {
                sb2.append(str.charAt(i10));
            } else {
                sb2.append("*");
            }
        }
        AFInAppEventType = sb2.toString();
    }

    public final boolean AFKeystoreWrapper() {
        return this.AFKeystoreWrapper;
    }
}
