package com.huawei.location.sdm.constant;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class Vw {
    private static final Map<Integer, String> yn;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(29, "Android10");
        hashMap.put(30, "Android11");
        hashMap.put(28, "Android9");
        hashMap.put(26, "Android8");
        hashMap.put(27, "Android8");
        hashMap.put(24, "Android7");
        hashMap.put(25, "Android7");
        yn = DesugarCollections.unmodifiableMap(hashMap);
    }

    public static String yn(int i) {
        return yn.get(Integer.valueOf(i));
    }
}
