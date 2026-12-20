package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFb1tSDK {
    private final String AFInAppEventParameterName;
    private final int AFInAppEventType;
    private final int values;

    public AFb1tSDK() {
    }

    public AFb1tSDK(String str, int i10, int i11) {
        this.AFInAppEventParameterName = str;
        this.values = i10;
        this.AFInAppEventType = i11;
    }

    public static Map<String, String> AFInAppEventParameterName(Map<String, String> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                hashMap.put(URLEncoder.encode(entry.getKey(), "utf-8"), URLEncoder.encode(entry.getValue(), "utf-8"));
            } catch (UnsupportedEncodingException e10) {
                AFLogger.afErrorLogForExcManagerOnly("failed to encode map", e10);
            }
        }
        return hashMap;
    }

    public final int hashCode() {
        String str = this.AFInAppEventParameterName;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.values) * 31) + this.AFInAppEventType;
    }
}
