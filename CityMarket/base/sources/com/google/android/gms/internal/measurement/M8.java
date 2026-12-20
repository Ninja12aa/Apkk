package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class M8 extends O1 implements InterfaceC1823q2 {
    private static final M8 zzh;
    private int zzb;
    private Y1 zzd;
    private Y1 zze;
    private Y1 zzf;
    private long zzg;

    static {
        M8 m10 = new M8();
        zzh = m10;
        O1.t(M8.class, m10);
    }

    private M8() {
        A2 a10 = A2.f17269e;
        this.zzd = a10;
        this.zze = a10;
        this.zzf = a10;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzh, "\u0004\u0004\u0000\u0001\u0004\u0007\u0004\u0000\u0003\u0000\u0004\u001a\u0005\u001a\u0006\u001b\u0007ဂ\u0000", new Object[]{"zzb", "zzd", "zze", "zzf", C1845r8.class, "zzg"});
        }
        if (i11 == 3) {
            return new M8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new K8(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(M8.class);
    }
}
