package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ob, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1798ob extends O1 implements InterfaceC1823q2 {
    private static final C1798ob zze;
    private int zzb;
    private boolean zzd;

    static {
        C1798ob c1798ob = new C1798ob();
        zze = c1798ob;
        O1.t(C1798ob.class, c1798ob);
    }

    private C1798ob() {
    }

    public static C1798ob y() {
        return zze;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zze, "\u0004\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003ဇ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i11 == 3) {
            return new C1798ob();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1781nb(bArr);
        }
        if (i11 == 5) {
            return zze;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1798ob.class);
    }
}
