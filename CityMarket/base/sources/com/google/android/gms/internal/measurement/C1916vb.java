package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.vb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1916vb extends O1 implements InterfaceC1823q2 {
    private static final C1916vb zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        C1916vb c1916vb = new C1916vb();
        zzf = c1916vb;
        O1.t(C1916vb.class, c1916vb);
    }

    private C1916vb() {
    }

    public static C1916vb A() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C1916vb();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1899ub(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1916vb.class);
    }

    public final String y() {
        return this.zzd;
    }

    public final long z() {
        return this.zze;
    }
}
