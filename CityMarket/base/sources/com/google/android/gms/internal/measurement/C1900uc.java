package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.uc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1900uc extends O1 implements InterfaceC1823q2 {
    private static final C1900uc zzd;
    private Y1 zzb = A2.f17269e;

    static {
        C1900uc c1900uc = new C1900uc();
        zzd = c1900uc;
        O1.t(C1900uc.class, c1900uc);
    }

    private C1900uc() {
    }

    public static C1900uc z(byte[] bArr, A1 a10) {
        return (C1900uc) O1.k(zzd, bArr, a10);
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i11 == 3) {
            return new C1900uc();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1883tc(bArr);
        }
        if (i11 == 5) {
            return zzd;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1900uc.class);
    }

    public final List y() {
        return this.zzb;
    }
}
