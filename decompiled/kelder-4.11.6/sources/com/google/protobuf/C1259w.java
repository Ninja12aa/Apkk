package com.google.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.protobuf.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1259w {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C1259w f8421a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1259w f8422b;

    static {
        C1259w c1259w = new C1259w();
        Map map = Collections.EMPTY_MAP;
        f8422b = c1259w;
    }

    public static C1259w a() {
        C1259w c1259w;
        C1259w c1259w2 = f8421a;
        if (c1259w2 != null) {
            return c1259w2;
        }
        synchronized (C1259w.class) {
            try {
                c1259w = f8421a;
                if (c1259w == null) {
                    Class cls = AbstractC1257v.f8420a;
                    C1259w c1259w3 = null;
                    if (cls != null) {
                        try {
                            c1259w3 = (C1259w) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c1259w = c1259w3 != null ? c1259w3 : f8422b;
                    f8421a = c1259w;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1259w;
    }
}
