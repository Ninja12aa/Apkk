package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class M extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f17553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f17554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O f17555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S f17556d;

    public /* synthetic */ M(L l9, byte[] bArr) {
        HashMap map = new HashMap();
        this.f17553a = map;
        HashMap map2 = new HashMap();
        this.f17554b = map2;
        map.putAll(l9.f17538a);
        map2.putAll(l9.f17539b);
        this.f17555c = l9.f17540c;
        this.f17556d = l9.f17541d;
    }

    @Override // com.google.android.gms.internal.measurement.P
    public final void a(C1786o c1786o, Object obj, D d10) {
        O o10 = (O) this.f17553a.get(c1786o);
        if (o10 != null) {
            o10.a(c1786o, obj, d10);
        } else {
            this.f17555c.a(c1786o, obj, d10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.P
    public final void b(C1786o c1786o, Iterator it, D d10) {
        N n10 = (N) this.f17554b.get(c1786o);
        if (n10 != null) {
            n10.a(c1786o, it, d10);
            return;
        }
        S s10 = this.f17556d;
        if (s10 != null && !this.f17553a.containsKey(c1786o)) {
            s10.a(c1786o, it, d10);
        } else {
            while (it.hasNext()) {
                a(c1786o, it.next(), d10);
            }
        }
    }
}
