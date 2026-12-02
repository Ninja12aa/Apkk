package com.huawei.location.constant;

import com.huawei.hms.mlsdk.common.internal.client.event.MonitorResult;
import com.huawei.hms.support.api.location.common.exception.LocationStatusCode;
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
        hashMap.put(10100, "ARGUMENTS_EMPTY");
        hashMap.put(10101, "ARGUMENTS_INVALID");
        hashMap.put(10102, "PERMISSION_DENIED");
        hashMap.put(10104, "NO_MATCHED_CALLBACK");
        hashMap.put(Integer.valueOf(LocationStatusCode.NETWORK_LOCATION_SERVICES_DISABLED), "NETWORK_LOCATION_SERVICES_DISABLED");
        hashMap.put(10803, "PERMISSION_DENIED");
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
