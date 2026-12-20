package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1738l2 {
    public static final boolean a(Object obj) {
        return !((C1721k2) obj).f18111a;
    }

    public static final C1721k2 b(Object obj, Object obj2) {
        C1721k2 c1721k2C = (C1721k2) obj;
        C1721k2 c1721k2 = (C1721k2) obj2;
        if (!c1721k2.isEmpty()) {
            if (!c1721k2C.f18111a) {
                c1721k2C = c1721k2C.c();
            }
            c1721k2C.h();
            if (!c1721k2.isEmpty()) {
                c1721k2C.putAll(c1721k2);
            }
        }
        return c1721k2C;
    }
}
