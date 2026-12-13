package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.crypto.tink.shaded.protobuf.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0600p {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C0600p f10898a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0600p f10899b;

    static {
        C0600p c0600p = new C0600p();
        Map map = Collections.EMPTY_MAP;
        f10899b = c0600p;
    }

    public static C0600p a() {
        C0600p c0600p;
        C0600p c0600p2 = f10898a;
        if (c0600p2 != null) {
            return c0600p2;
        }
        synchronized (C0600p.class) {
            try {
                c0600p = f10898a;
                if (c0600p == null) {
                    Class cls = AbstractC0599o.f10896a;
                    C0600p c0600p3 = null;
                    if (cls != null) {
                        try {
                            c0600p3 = (C0600p) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c0600p = c0600p3 != null ? c0600p3 : f10899b;
                    f10898a = c0600p;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0600p;
    }
}
