package com.google.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.protobuf.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0631n {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C0631n f11380a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0631n f11381b;

    static {
        C0631n c0631n = new C0631n();
        Map map = Collections.EMPTY_MAP;
        f11381b = c0631n;
    }

    public static C0631n a() {
        C0631n c0631n;
        C0631n c0631n2 = f11380a;
        if (c0631n2 != null) {
            return c0631n2;
        }
        synchronized (C0631n.class) {
            try {
                c0631n = f11380a;
                if (c0631n == null) {
                    Class cls = AbstractC0630m.f11373a;
                    C0631n c0631n3 = null;
                    if (cls != null) {
                        try {
                            c0631n3 = (C0631n) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c0631n = c0631n3 != null ? c0631n3 : f11381b;
                    f11380a = c0631n;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0631n;
    }
}
