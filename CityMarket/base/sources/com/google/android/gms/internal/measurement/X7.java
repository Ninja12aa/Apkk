package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X7 extends O1 implements InterfaceC1823q2 {
    private static final X7 zzg;
    private int zzb;
    private String zzd = "";
    private Y1 zze = A2.f17269e;
    private boolean zzf;

    static {
        X7 x10 = new X7();
        zzg = x10;
        O1.t(X7.class, x10);
    }

    private X7() {
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zzd", "zze", C1677h8.class, "zzf"});
        }
        if (i11 == 3) {
            return new X7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new W7(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(X7.class);
    }

    public final String y() {
        return this.zzd;
    }
}
