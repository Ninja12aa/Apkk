package com.google.android.gms.internal.measurement;

import a1.C0611j;
import n3.C1645B;
import n3.C1646C;

/* loaded from: classes.dex */
public final class L6 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7023a = false;

    /* renamed from: b, reason: collision with root package name */
    public final String f7024b;

    /* renamed from: c, reason: collision with root package name */
    public final U f7025c;

    /* renamed from: d, reason: collision with root package name */
    public final C1645B f7026d;

    /* renamed from: e, reason: collision with root package name */
    public final C0611j f7027e;

    /* JADX WARN: Removed duplicated region for block: B:105:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public L6(com.google.android.gms.internal.measurement.Q5 r33, a1.C0611j r34) {
        /*
            Method dump skipped, instructions count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.L6.<init>(com.google.android.gms.internal.measurement.Q5, a1.j):void");
    }

    public L6(N6 n6, C0611j c0611j) {
        N6.A().equals(n6);
        this.f7024b = n6.t();
        this.f7025c = n6.u();
        int i5 = n3.m.f11365U;
        Object[] objArr = C1646C.f11333a0;
        int y6 = n6.y() + 3;
        Y2.Q.b(y6, "expectedSize");
        B4.a aVar = new B4.a(y6, 6);
        for (P6 p6 : n6.x()) {
            int G5 = p6.G();
            int i6 = G5 - 1;
            if (G5 == 0) {
                throw null;
            }
            if (i6 == 0) {
                aVar.i(p6.t(), Long.valueOf(p6.u()));
            } else if (i6 == 1) {
                aVar.i(p6.t(), Boolean.valueOf(p6.v()));
            } else if (i6 == 2) {
                aVar.i(p6.t(), Double.valueOf(p6.w()));
            } else if (i6 == 3) {
                aVar.i(p6.t(), p6.x());
            } else if (i6 == 4) {
                aVar.i(p6.t(), p6.y().q());
            }
        }
        aVar.i("__phenotype_server_token", n6.v());
        aVar.i("__phenotype_snapshot_token", n6.t());
        aVar.i("__phenotype_configuration_version", Long.valueOf(n6.w()));
        this.f7026d = aVar.e(false);
        this.f7027e = c0611j;
    }
}
