package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class S {
    public static void a(Object obj, Object obj2) {
        Q q6 = (Q) obj;
        if (obj2 == null) {
            if (!q6.isEmpty()) {
                Iterator it = q6.entrySet().iterator();
                if (!it.hasNext()) {
                    return;
                }
                Map.Entry entry = (Map.Entry) it.next();
                entry.getKey();
                entry.getValue();
                throw null;
            }
            return;
        }
        throw new ClassCastException();
    }

    public static Q b(Object obj, Object obj2) {
        Q q6 = (Q) obj;
        Q q7 = (Q) obj2;
        if (!q7.isEmpty()) {
            if (!q6.f6976H) {
                q6 = q6.c();
            }
            q6.b();
            if (!q7.isEmpty()) {
                q6.putAll(q7);
            }
        }
        return q6;
    }
}
