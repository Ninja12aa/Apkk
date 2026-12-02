package com.google.android.gms.internal.auth;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Z {
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.LinkedHashMap, com.google.android.gms.internal.auth.Y] */
    public static final Y a(Object obj, Object obj2) {
        Y y2 = (Y) obj;
        Y y6 = (Y) obj2;
        if (!y6.isEmpty()) {
            if (!y2.f6584H) {
                if (y2.isEmpty()) {
                    y2 = new Y();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(y2);
                    linkedHashMap.f6584H = true;
                    y2 = linkedHashMap;
                }
            }
            y2.a();
            if (!y6.isEmpty()) {
                y2.putAll(y6);
            }
        }
        return y2;
    }
}
