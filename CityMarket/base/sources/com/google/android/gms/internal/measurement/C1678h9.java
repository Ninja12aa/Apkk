package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1678h9 extends O1 implements InterfaceC1823q2 {
    private static final C1678h9 zzd;
    private Y1 zzb = A2.f17269e;

    static {
        C1678h9 c1678h9 = new C1678h9();
        zzd = c1678h9;
        O1.t(C1678h9.class, c1678h9);
    }

    private C1678h9() {
    }

    public static C1678h9 A() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C1728k9.class});
        }
        if (i11 == 3) {
            return new C1678h9();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1661g9(bArr);
        }
        if (i11 == 5) {
            return zzd;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1678h9.class);
    }

    public final List y() {
        return this.zzb;
    }

    public final int z() {
        return this.zzb.size();
    }
}
