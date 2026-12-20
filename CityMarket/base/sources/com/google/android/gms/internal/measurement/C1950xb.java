package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.xb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1950xb extends O1 implements InterfaceC1823q2 {
    private static final C1950xb zzf;
    private int zzb;
    private C1848rb zzd;
    private C1882tb zze;

    static {
        C1950xb c1950xb = new C1950xb();
        zzf = c1950xb;
        O1.t(C1950xb.class, c1950xb);
    }

    private C1950xb() {
    }

    public static C1950xb A(byte[] bArr, A1 a10) {
        return (C1950xb) O1.k(zzf, bArr, a10);
    }

    public static C1933wb B() {
        return (C1933wb) zzf.o();
    }

    public final /* synthetic */ void C(C1848rb c1848rb) {
        this.zzd = c1848rb;
        this.zzb |= 1;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C1950xb();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1933wb(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1950xb.class);
    }

    public final C1848rb y() {
        C1848rb c1848rb = this.zzd;
        return c1848rb == null ? C1848rb.O() : c1848rb;
    }

    public final C1882tb z() {
        C1882tb c1882tb = this.zze;
        return c1882tb == null ? C1882tb.y() : c1882tb;
    }
}
