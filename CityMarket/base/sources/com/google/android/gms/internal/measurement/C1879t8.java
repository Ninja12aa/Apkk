package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1879t8 extends O1 implements InterfaceC1823q2 {
    private static final C1879t8 zzk;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        C1879t8 c1879t8 = new C1879t8();
        zzk = c1879t8;
        O1.t(C1879t8.class, c1879t8);
    }

    private C1879t8() {
    }

    public static C1879t8 F() {
        return zzk;
    }

    public final boolean A() {
        return this.zzf;
    }

    public final boolean B() {
        return this.zzg;
    }

    public final boolean C() {
        return this.zzh;
    }

    public final boolean D() {
        return this.zzi;
    }

    public final boolean E() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C1879t8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1862s8(bArr);
        }
        if (i11 == 5) {
            return zzk;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1879t8.class);
    }

    public final boolean y() {
        return this.zzd;
    }

    public final boolean z() {
        return this.zze;
    }
}
