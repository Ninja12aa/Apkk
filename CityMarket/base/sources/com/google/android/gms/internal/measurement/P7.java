package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P7 extends O1 implements InterfaceC1823q2 {
    private static final P7 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        P7 p10 = new P7();
        zzf = p10;
        O1.t(P7.class, p10);
    }

    private P7() {
    }

    public final int A() {
        int iW = B8.h.w(this.zze);
        if (iW == 0) {
            return 1;
        }
        return iW;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            R7 r10 = R7.f17669a;
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", r10, "zze", r10});
        }
        if (i11 == 3) {
            return new P7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new O7(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(P7.class);
    }

    public final int z() {
        int iW = B8.h.w(this.zzd);
        if (iW == 0) {
            return 1;
        }
        return iW;
    }
}
