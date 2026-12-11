package com.google.android.gms.internal.measurement;

import h0.C1439j;

/* loaded from: classes.dex */
public final class R7 extends S7 {

    /* renamed from: e, reason: collision with root package name */
    public static final S7 f7109e;

    /* renamed from: f, reason: collision with root package name */
    public static final S7 f7110f;

    static {
        S7 b2 = new R7(null, new C1439j(0)).b();
        f7109e = b2;
        R7 r7 = new R7(b2, new C1439j(0));
        boolean z2 = !r7.f7119c;
        Boolean bool = Boolean.TRUE;
        X2.E4.i(z2, "Can't mutate after handing to trace");
        Q7 q7 = S7.f7116d;
        X2.E4.i(!r7.c(), "Key already present");
        r7.f7118b.put(q7, bool);
        f7110f = r7.b();
    }
}
