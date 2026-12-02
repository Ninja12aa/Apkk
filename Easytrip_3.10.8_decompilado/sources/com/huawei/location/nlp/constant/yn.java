package com.huawei.location.nlp.constant;

import com.huawei.hms.mlsdk.common.internal.client.event.MonitorResult;
import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class yn {
    private static final Map<Integer, String> yn;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(0, MonitorResult.SUCCESS);
        hashMap.put(10000, "INTERNAL_ERROR");
        hashMap.put(10100, "SCAN_RESULT_ERROR");
        hashMap.put(11000, "LOCATION_CLOUD_ERROR");
        yn = DesugarCollections.unmodifiableMap(hashMap);
    }

    public static String yn(int i) {
        String str = yn.get(Integer.valueOf(i));
        if (str != null) {
            return str;
        }
        return "unknown error code:" + i;
    }
}
