package com.google.android.gms.internal.measurement;

import java.io.InputStream;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1551a1 implements InterfaceC1941x2 {
    static {
        A1 a10 = A1.f17265b;
        int i10 = C1585c1.f17929a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1941x2
    public final O1 a(InputStream inputStream, A1 a10) throws C1603d2 {
        AbstractC1805p1 abstractC1805p1H = AbstractC1805p1.h(inputStream);
        O1 o1J = O1.j(((K1) this).f17520a, abstractC1805p1H, a10);
        abstractC1805p1H.l(0);
        if (O1.v(o1J, true)) {
            return o1J;
        }
        throw new C1603d2(new K2(o1J).getMessage());
    }
}
