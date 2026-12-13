package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class O {
    public static void a(Object obj, Object obj2) {
        N n2 = (N) obj;
        if (obj2 != null) {
            throw new ClassCastException();
        }
        if (n2.isEmpty()) {
            return;
        }
        Iterator it = n2.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    public static N b(Object obj, Object obj2) {
        N n2 = (N) obj;
        N n5 = (N) obj2;
        if (!n5.isEmpty()) {
            if (!n2.f10815a) {
                n2 = n2.c();
            }
            n2.b();
            if (!n5.isEmpty()) {
                n2.putAll(n5);
            }
        }
        return n2;
    }
}
