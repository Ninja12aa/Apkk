package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class S implements N {
    @Override // com.google.android.gms.internal.measurement.N
    public final void a(C1786o c1786o, Iterator it, D d10) {
        if (!c1786o.f18191c) {
            throw new IllegalStateException("non repeating key");
        }
        if (!c1786o.f18192d || ((T0) T0.f17703b.get()).f17704a <= 20) {
            c1786o.a(it, d10);
            return;
        }
        while (it.hasNext()) {
            d10.a(it.next(), c1786o.f18189a);
        }
    }
}
