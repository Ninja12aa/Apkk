package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1744l8 extends O1 implements InterfaceC1823q2 {
    private static final C1744l8 zzi;
    private int zzb;
    private int zzg;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";

    static {
        C1744l8 c1744l8 = new C1744l8();
        zzi = c1744l8;
        O1.t(C1744l8.class, c1744l8);
    }

    private C1744l8() {
    }

    public static C1744l8 A() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C1744l8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1727k8(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1744l8.class);
    }

    public final int y() {
        return this.zzg;
    }

    public final String z() {
        return this.zzh;
    }
}
