package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0783b0 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C0783b0 f7248a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0783b0 f7249b;

    static {
        C0783b0 c0783b0 = new C0783b0();
        Map map = Collections.EMPTY_MAP;
        f7249b = c0783b0;
    }

    public static C0783b0 a() {
        C0783b0 c0783b0 = f7248a;
        if (c0783b0 != null) {
            return c0783b0;
        }
        synchronized (C0783b0.class) {
            try {
                C0783b0 c0783b02 = f7248a;
                if (c0783b02 != null) {
                    return c0783b02;
                }
                int i5 = O.f7054a;
                C0783b0 c6 = AbstractC0823f0.c();
                f7248a = c6;
                return c6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
